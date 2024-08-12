package projetstage.dispoapp.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Table(name = "categorie_motif")
public class Categorie_motif implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id_categorie ;
    @Column(name = "libelle")
    private String libelle;
    @Column(name = "couleur")
        private String couleur;

//    @OneToMany(mappedBy = "categorie")
//   private List<Motif> motifList ;
}
