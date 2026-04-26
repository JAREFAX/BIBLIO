package ma.emsi.myapp.retard_oncf.repo;

import ma.emsi.myapp.retard_oncf.domain.Retard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RetardRepository extends JpaRepository<Retard, Integer> {
    List<Retard> findByVoyageId(Integer voyageId);
}

