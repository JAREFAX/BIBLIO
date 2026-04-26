package ma.emsi.myapp.retard_oncf.web.dto;

import jakarta.validation.constraints.NotNull;
import ma.emsi.myapp.retard_oncf.domain.Billet;
import ma.emsi.myapp.retard_oncf.domain.Reservation;

import java.time.LocalDateTime;

public final class ReservationDtos {
    private ReservationDtos() {}

    public record ReserveRequest(
            @NotNull Integer voyageurId,
            @NotNull Integer voyageId
    ) {}

    public record CancelRequest(
            @NotNull Integer reservationId
    ) {}

    public record WaitlistRequest(
            @NotNull Integer voyageurId,
            @NotNull Integer voyageId
    ) {}

    public record ReservationResponse(
            Integer id,
            LocalDateTime date,
            Reservation.Status statut,
            Integer voyageurId,
            Integer voyageId,
            Integer billetId,
            String siege,
            Billet.Status billetStatut
    ) {}
}

