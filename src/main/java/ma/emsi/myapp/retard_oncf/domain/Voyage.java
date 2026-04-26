package ma.emsi.myapp.retard_oncf.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Voyage {
    public enum Status {
        PLANIFIE,
        RETARDE,
        ANNULE,
        TERMINE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String depart;

    @NotBlank
    private String destination;

    @NotNull
    private LocalDateTime dateHeure;

    @Min(0)
    private int placesDisponibles;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status statut;

    @PrePersist
    void prePersist() {
        if (statut == null) statut = Status.PLANIFIE;
    }
}

