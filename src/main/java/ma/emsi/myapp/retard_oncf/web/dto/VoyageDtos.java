package ma.emsi.myapp.retard_oncf.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ma.emsi.myapp.retard_oncf.domain.Voyage;

import java.time.LocalDateTime;

public final class VoyageDtos {
    private VoyageDtos() {}

    public record CreateVoyageRequest(
            @NotBlank String depart,
            @NotBlank String destination,
            @NotNull LocalDateTime dateHeure,
            @Min(0) int placesDisponibles
    ) {}

    public record UpdateVoyageRequest(
            @NotBlank String depart,
            @NotBlank String destination,
            @NotNull LocalDateTime dateHeure,
            @Min(0) int placesDisponibles,
            @NotNull Voyage.Status statut
    ) {}

    public record VoyageResponse(
            Integer id,
            String depart,
            String destination,
            LocalDateTime dateHeure,
            int placesDisponibles,
            Voyage.Status statut
    ) {}
}

