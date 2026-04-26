package ma.emsi.myapp.retard_oncf.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.service.AuthService;
import ma.emsi.myapp.retard_oncf.web.dto.AuthDtos;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/voyageur/login")
    public AuthDtos.LoginResponse loginVoyageur(@Valid @RequestBody AuthDtos.LoginRequest req) {
        return authService.loginVoyageur(req);
    }

    @PostMapping("/agent/login")
    public AuthDtos.LoginResponse loginAgent(@Valid @RequestBody AuthDtos.LoginRequest req) {
        return authService.loginAgent(req);
    }
}

