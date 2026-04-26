package ma.emsi.myapp.retard_oncf.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.service.ReservationService;
import ma.emsi.myapp.retard_oncf.web.dto.ReservationDtos;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping("/reserve")
    public ReservationDtos.ReservationResponse reserve(@Valid @RequestBody ReservationDtos.ReserveRequest req) {
        return reservationService.reserver(req.voyageurId(), req.voyageId());
    }

    @PostMapping("/cancel")
    public ReservationDtos.ReservationResponse cancel(@Valid @RequestBody ReservationDtos.CancelRequest req) {
        return reservationService.annuler(req.reservationId());
    }

    @PostMapping("/waitlist")
    public void waitlist(@Valid @RequestBody ReservationDtos.WaitlistRequest req) {
        reservationService.inscrireListeAttente(req.voyageurId(), req.voyageId());
    }

    @GetMapping("/by-voyageur/{voyageurId}")
    public List<ReservationDtos.ReservationResponse> byVoyageur(@PathVariable Integer voyageurId) {
        return reservationService.listByVoyageur(voyageurId);
    }
}

