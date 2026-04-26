package ma.emsi.myapp.retard_oncf.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        uniqueConstraints = @UniqueConstraint(
                name = "uq_liste_attente_voyage_voyageur",
                columnNames = {"voyage_id", "voyageur_id"}
        )
)
public class ListeAttente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDateTime dateInscription;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Voyage voyage;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Voyageur voyageur;
}

