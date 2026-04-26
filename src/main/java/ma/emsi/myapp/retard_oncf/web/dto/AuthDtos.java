package ma.emsi.myapp.retard_oncf.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public final class AuthDtos {
    private AuthDtos() {}

    public record LoginRequest(
            @NotBlank @Email String email,
            @NotBlank String motDePasse
    ) {}

    public record LoginResponse(
            String type,
            Integer id,
            String nom,
            String email
    ) {}
}

