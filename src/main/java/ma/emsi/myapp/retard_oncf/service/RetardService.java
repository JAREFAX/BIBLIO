package ma.emsi.myapp.retard_oncf.service;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.domain.Retard;
import ma.emsi.myapp.retard_oncf.domain.Reservation;
import ma.emsi.myapp.retard_oncf.domain.Voyage;
import ma.emsi.myapp.retard_oncf.repo.ListeAttenteRepository;
import ma.emsi.myapp.retard_oncf.repo.ReservationRepository;
import ma.emsi.myapp.retard_oncf.repo.RetardRepository;
import ma.emsi.myapp.retard_oncf.repo.VoyageRepository;
import ma.emsi.myapp.retard_oncf.web.dto.RetardDtos;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RetardService {
    private final VoyageRepository voyageRepository;
    private final RetardRepository retardRepository;
    private final ReservationRepository reservationRepository;
    private final ListeAttenteRepository listeAttenteRepository;
    private final NotificationService notificationService;

    @Transactional
    public RetardDtos.RetardResponse declarerRetard(Integer voyageId, int duree, String raison) {
        var voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() -> new IllegalArgumentException("Voyage introuvable"));

        var retard = Retard.builder()
                .voyage(voyage)
                .duree(duree)
                .raison(raison)
                .build();
        retard = retardRepository.save(retard);

        voyage.setStatut(Voyage.Status.RETARDE);

        var message = "Retard déclaré sur le voyage #" + voyage.getId() + " (" + duree + " min) - Raison: " + raison;
        var notified = new HashSet<Integer>();

        for (var r : reservationRepository.findByVoyageId(voyageId)) {
            if (r.getStatut() == Reservation.Status.CONFIRMEE && notified.add(r.getVoyageur().getId())) {
                notificationService.notifyVoyageur(r.getVoyageur(), message);
            }
        }

        for (var w : listeAttenteRepository.findByVoyageIdOrderByDateInscriptionAsc(voyageId)) {
            if (notified.add(w.getVoyageur().getId())) {
                notificationService.notifyVoyageur(w.getVoyageur(), message);
            }
        }

        return new RetardDtos.RetardResponse(retard.getId(), voyage.getId(), retard.getDuree(), retard.getRaison());
    }

    @Transactional(readOnly = true)
    public List<RetardDtos.RetardResponse> listByVoyage(Integer voyageId) {
        return retardRepository.findByVoyageId(voyageId).stream()
                .map(r -> new RetardDtos.RetardResponse(r.getId(), r.getVoyage().getId(), r.getDuree(), r.getRaison()))
                .toList();
    }
}

