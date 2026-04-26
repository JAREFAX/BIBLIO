package ma.emsi.myapp.retard_oncf.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class RetardDtos {
    private RetardDtos() {}

    public record DeclareRetardRequest(
            @NotNull Integer voyageId,
            @Min(0) int duree,
            @NotBlank String raison
    ) {}

    public record RetardResponse(
            Integer id,
            Integer voyageId,
            int duree,
            String raison
    ) {}
}

