package projetstage.dispoapp.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Table(name = "absence")
public class Indisponibilité implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_absence;
    @Column(name = "exercice")
    private Integer exercice;
    @Column(name = "date_debut")
    private String debut;
    @Column(name = "date_fin")
    private String fin;
    @Column(name = "matricule_employe")
    private String employe;
    @Column(name = "id_categorie_motif")
    private Integer categorie;
    @Column(name = "id_motif")
    private Integer motif;

}


