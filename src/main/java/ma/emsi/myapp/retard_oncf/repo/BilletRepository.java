package ma.emsi.myapp.retard_oncf.repo;

import ma.emsi.myapp.retard_oncf.domain.Billet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BilletRepository extends JpaRepository<Billet, Integer> {
}

