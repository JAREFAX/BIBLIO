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
public class Reservation {
    public enum Status {
        EN_ATTENTE,
        CONFIRMEE,
        ANNULEE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status statut;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Voyageur voyageur;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Voyage voyage;

    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Billet billet;

    @PrePersist
    void prePersist() {
        if (date == null) date = LocalDateTime.now();
        if (statut == null) statut = Status.EN_ATTENTE;
    }

    public void confirmer() {
        this.statut = Status.CONFIRMEE;
        if (this.billet != null) this.billet.generer();
    }

    public void annuler() {
        this.statut = Status.ANNULEE;
        if (this.billet != null) this.billet.annuler();
    }
}

