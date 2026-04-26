package ma.emsi.myapp.retard_oncf.repo;

import ma.emsi.myapp.retard_oncf.domain.AgentONCF;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AgentONCFRepository extends JpaRepository<AgentONCF, Integer> {
    Optional<AgentONCF> findByEmailIgnoreCase(String email);
}

