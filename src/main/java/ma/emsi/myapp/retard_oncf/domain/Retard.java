package ma.emsi.myapp.retard_oncf.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Retard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Min(0)
    private int duree;

    @Column(nullable = false)
    private String raison;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Voyage voyage;
}

