package ma.emsi.myapp.retard_oncf.service;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.domain.Voyage;
import ma.emsi.myapp.retard_oncf.repo.VoyageRepository;
import ma.emsi.myapp.retard_oncf.web.dto.VoyageDtos;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoyageService {
    private final VoyageRepository voyageRepository;

    @Transactional(readOnly = true)
    public List<VoyageDtos.VoyageResponse> list() {
        return voyageRepository.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public VoyageDtos.VoyageResponse get(Integer id) {
        return toDto(voyageRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Voyage introuvable")));
    }

    @Transactional
    public VoyageDtos.VoyageResponse create(VoyageDtos.CreateVoyageRequest req) {
        var v = Voyage.builder()
                .depart(req.depart())
                .destination(req.destination())
                .dateHeure(req.dateHeure())
                .placesDisponibles(req.placesDisponibles())
                .statut(Voyage.Status.PLANIFIE)
                .build();
        return toDto(voyageRepository.save(v));
    }

    @Transactional
    public VoyageDtos.VoyageResponse update(Integer id, VoyageDtos.UpdateVoyageRequest req) {
        var v = voyageRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Voyage introuvable"));
        v.setDepart(req.depart());
        v.setDestination(req.destination());
        v.setDateHeure(req.dateHeure());
        v.setPlacesDisponibles(req.placesDisponibles());
        v.setStatut(req.statut());
        return toDto(voyageRepository.save(v));
    }

    @Transactional
    public void delete(Integer id) {
        if (!voyageRepository.existsById(id)) throw new IllegalArgumentException("Voyage introuvable");
        voyageRepository.deleteById(id);
    }

    private VoyageDtos.VoyageResponse toDto(Voyage v) {
        return new VoyageDtos.VoyageResponse(
                v.getId(),
                v.getDepart(),
                v.getDestination(),
                v.getDateHeure(),
                v.getPlacesDisponibles(),
                v.getStatut()
        );
    }
}

