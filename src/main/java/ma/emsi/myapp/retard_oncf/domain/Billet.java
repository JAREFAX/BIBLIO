package ma.emsi.myapp.retard_oncf.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Billet {
    public enum Status {
        ACTIF,
        ANNULE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String siege;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status statut;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private Reservation reservation;

    @PrePersist
    void prePersist() {
        if (statut == null) statut = Status.ACTIF;
    }

    public void generer() {
        this.statut = Status.ACTIF;
    }

    public void annuler() {
        this.statut = Status.ANNULE;
    }
}

