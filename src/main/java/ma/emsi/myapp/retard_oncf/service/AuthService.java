package ma.emsi.myapp.retard_oncf.service;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.repo.AgentONCFRepository;
import ma.emsi.myapp.retard_oncf.repo.VoyageurRepository;
import ma.emsi.myapp.retard_oncf.web.dto.AuthDtos;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final VoyageurRepository voyageurRepository;
    private final AgentONCFRepository agentONCFRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthDtos.LoginResponse loginVoyageur(AuthDtos.LoginRequest req) {
        var v = voyageurRepository.findByEmailIgnoreCase(req.email())
                .orElseThrow(() -> new IllegalArgumentException("Email ou mot de passe invalide"));
        if (!passwordEncoder.matches(req.motDePasse(), v.getMotDePasseHash())) {
            throw new IllegalArgumentException("Email ou mot de passe invalide");
        }
        return new AuthDtos.LoginResponse("VOYAGEUR", v.getId(), v.getNom(), v.getEmail());
    }

    public AuthDtos.LoginResponse loginAgent(AuthDtos.LoginRequest req) {
        var a = agentONCFRepository.findByEmailIgnoreCase(req.email())
                .orElseThrow(() -> new IllegalArgumentException("Email ou mot de passe invalide"));
        if (!passwordEncoder.matches(req.motDePasse(), a.getMotDePasseHash())) {
            throw new IllegalArgumentException("Email ou mot de passe invalide");
        }
        return new AuthDtos.LoginResponse("AGENT_ONCF", a.getId(), a.getNom(), a.getEmail());
    }
}

