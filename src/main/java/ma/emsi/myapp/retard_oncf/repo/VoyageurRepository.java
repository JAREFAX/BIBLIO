package ma.emsi.myapp.retard_oncf.repo;

import ma.emsi.myapp.retard_oncf.domain.Voyageur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VoyageurRepository extends JpaRepository<Voyageur, Integer> {
    Optional<Voyageur> findByEmailIgnoreCase(String email);
}

