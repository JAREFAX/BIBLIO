package ma.emsi.myapp.retard_oncf.service;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.domain.Billet;
import ma.emsi.myapp.retard_oncf.domain.Reservation;
import ma.emsi.myapp.retard_oncf.domain.Voyage;
import ma.emsi.myapp.retard_oncf.domain.Voyageur;
import ma.emsi.myapp.retard_oncf.repo.*;
import ma.emsi.myapp.retard_oncf.web.dto.ReservationDtos;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final VoyageRepository voyageRepository;
    private final VoyageurRepository voyageurRepository;
    private final ReservationRepository reservationRepository;
    private final BilletRepository billetRepository;
    private final ListeAttenteRepository listeAttenteRepository;
    private final NotificationService notificationService;

    @Transactional
    public ReservationDtos.ReservationResponse reserver(Integer voyageurId, Integer voyageId) {
        var voyageur = voyageurRepository.findById(voyageurId)
                .orElseThrow(() -> new IllegalArgumentException("Voyageur introuvable"));
        var voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() -> new IllegalArgumentException("Voyage introuvable"));

        var reservation = Reservation.builder()
                .voyageur(voyageur)
                .voyage(voyage)
                .date(LocalDateTime.now())
                .build();

        if (voyage.getPlacesDisponibles() > 0) {
            voyage.setPlacesDisponibles(voyage.getPlacesDisponibles() - 1);
            reservation.confirmer();
            reservation = reservationRepository.save(reservation);
            var billet = Billet.builder()
                    .reservation(reservation)
                    .statut(Billet.Status.ACTIF)
                    .siege(null)
                    .build();
            billet = billetRepository.save(billet);
            reservation.setBillet(billet);
            notificationService.notifyVoyageur(voyageur, "Votre réservation #" + reservation.getId() + " est confirmée.");
        } else {
            reservation.setStatut(Reservation.Status.EN_ATTENTE);
            reservation = reservationRepository.save(reservation);
            inscrireListeAttenteInternal(voyageur, voyage);
            notificationService.notifyVoyageur(voyageur, "Vous êtes en liste d'attente pour le voyage #" + voyage.getId() + ".");
        }

        return toDto(reservationRepository.save(reservation));
    }

    @Transactional
    public ReservationDtos.ReservationResponse annuler(Integer reservationId) {
        var reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Réservation introuvable"));

        if (reservation.getStatut() == Reservation.Status.ANNULEE) {
            return toDto(reservation);
        }

        var voyage = reservation.getVoyage();
        var voyageur = reservation.getVoyageur();

        var wasConfirmed = reservation.getStatut() == Reservation.Status.CONFIRMEE;
        reservation.annuler();

        if (wasConfirmed) {
            voyage.setPlacesDisponibles(voyage.getPlacesDisponibles() + 1);
            reattribuerPlaceInternal(voyage);
        } else {
            listeAttenteRepository.deleteByVoyageIdAndVoyageurId(voyage.getId(), voyageur.getId());
        }

        notificationService.notifyVoyageur(voyageur, "Votre réservation #" + reservation.getId() + " a été annulée.");
        return toDto(reservationRepository.save(reservation));
    }

    @Transactional(readOnly = true)
    public List<ReservationDtos.ReservationResponse> listByVoyageur(Integer voyageurId) {
        return reservationRepository.findByVoyageurId(voyageurId).stream().map(this::toDto).toList();
    }

    @Transactional
    public void inscrireListeAttente(Integer voyageurId, Integer voyageId) {
        var voyageur = voyageurRepository.findById(voyageurId)
                .orElseThrow(() -> new IllegalArgumentException("Voyageur introuvable"));
        var voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() -> new IllegalArgumentException("Voyage introuvable"));
        inscrireListeAttenteInternal(voyageur, voyage);
        notificationService.notifyVoyageur(voyageur, "Inscription liste d'attente (voyage #" + voyage.getId() + ").");
    }

    private void inscrireListeAttenteInternal(Voyageur voyageur, Voyage voyage) {
        var existing = listeAttenteRepository.findByVoyageIdAndVoyageurId(voyage.getId(), voyageur.getId());
        if (existing.isPresent()) return;
        listeAttenteRepository.save(ma.emsi.myapp.retard_oncf.domain.ListeAttente.builder()
                .voyage(voyage)
                .voyageur(voyageur)
                .dateInscription(LocalDateTime.now())
                .build());
    }

    private void reattribuerPlaceInternal(Voyage voyage) {
        if (voyage.getPlacesDisponibles() <= 0) return;
        var waiting = listeAttenteRepository.findByVoyageIdOrderByDateInscriptionAsc(voyage.getId());
        if (waiting.isEmpty()) return;

        var first = waiting.getFirst();
        var voyageur = first.getVoyageur();

        Optional<Reservation> maybeReservation = reservationRepository.findByVoyageId(voyage.getId()).stream()
                .filter(r -> r.getVoyageur().getId().equals(voyageur.getId()))
                .filter(r -> r.getStatut() == Reservation.Status.EN_ATTENTE)
                .findFirst();

        Reservation reservation = maybeReservation.orElseGet(() -> Reservation.builder()
                .voyage(voyage)
                .voyageur(voyageur)
                .date(LocalDateTime.now())
                .statut(Reservation.Status.EN_ATTENTE)
                .build());

        voyage.setPlacesDisponibles(voyage.getPlacesDisponibles() - 1);
        reservation.confirmer();
        reservation = reservationRepository.save(reservation);

        if (reservation.getBillet() == null) {
            var billet = Billet.builder()
                    .reservation(reservation)
                    .statut(Billet.Status.ACTIF)
                    .siege(null)
                    .build();
            billet = billetRepository.save(billet);
            reservation.setBillet(billet);
        } else {
            reservation.getBillet().generer();
        }

        listeAttenteRepository.deleteById(first.getId());
        notificationService.notifyVoyageur(voyageur, "Une place s'est libérée: votre réservation #" + reservation.getId() + " est confirmée.");
    }

    private ReservationDtos.ReservationResponse toDto(Reservation r) {
        Integer billetId = null;
        String siege = null;
        Billet.Status billetStatus = null;
        if (r.getBillet() != null) {
            billetId = r.getBillet().getId();
            siege = r.getBillet().getSiege();
            billetStatus = r.getBillet().getStatut();
        }
        return new ReservationDtos.ReservationResponse(
                r.getId(),
                r.getDate(),
                r.getStatut(),
                r.getVoyageur().getId(),
                r.getVoyage().getId(),
                billetId,
                siege,
                billetStatus
        );
    }
}

