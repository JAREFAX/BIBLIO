package ma.emsi.myapp.retard_oncf.repo;

import ma.emsi.myapp.retard_oncf.domain.ListeAttente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ListeAttenteRepository extends JpaRepository<ListeAttente, Integer> {
    List<ListeAttente> findByVoyageIdOrderByDateInscriptionAsc(Integer voyageId);
    Optional<ListeAttente> findByVoyageIdAndVoyageurId(Integer voyageId, Integer voyageurId);
    void deleteByVoyageIdAndVoyageurId(Integer voyageId, Integer voyageurId);
}

