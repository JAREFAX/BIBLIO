package ma.emsi.myapp.retard_oncf.config;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.domain.AgentONCF;
import ma.emsi.myapp.retard_oncf.domain.Voyage;
import ma.emsi.myapp.retard_oncf.domain.Voyageur;
import ma.emsi.myapp.retard_oncf.repo.AgentONCFRepository;
import ma.emsi.myapp.retard_oncf.repo.VoyageRepository;
import ma.emsi.myapp.retard_oncf.repo.VoyageurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DevDataSeeder {
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seed(
            VoyageurRepository voyageurRepository,
            AgentONCFRepository agentONCFRepository,
            VoyageRepository voyageRepository
    ) {
        return args -> {
            if (voyageurRepository.count() == 0) {
                voyageurRepository.save(Voyageur.builder()
                        .nom("Voyageur Demo")
                        .email("voyageur@demo.com")
                        .motDePasseHash(passwordEncoder.encode("demo123"))
                        .build());
            }
            if (agentONCFRepository.count() == 0) {
                agentONCFRepository.save(AgentONCF.builder()
                        .nom("Agent Demo")
                        .email("agent@demo.com")
                        .motDePasseHash(passwordEncoder.encode("demo123"))
                        .build());
            }
            if (voyageRepository.count() == 0) {
                voyageRepository.save(Voyage.builder()
                        .depart("Rabat")
                        .destination("Casablanca")
                        .dateHeure(LocalDateTime.now().plusDays(1))
                        .placesDisponibles(2)
                        .statut(Voyage.Status.PLANIFIE)
                        .build());
                voyageRepository.save(Voyage.builder()
                        .depart("Kenitra")
                        .destination("Tanger")
                        .dateHeure(LocalDateTime.now().plusDays(2))
                        .placesDisponibles(0)
                        .statut(Voyage.Status.PLANIFIE)
                        .build());
            }
        };
    }
}

