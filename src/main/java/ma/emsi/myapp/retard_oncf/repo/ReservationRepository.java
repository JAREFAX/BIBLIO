package ma.emsi.myapp.retard_oncf.repo;

import ma.emsi.myapp.retard_oncf.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByVoyageurId(Integer voyageurId);
    List<Reservation> findByVoyageId(Integer voyageId);
}

