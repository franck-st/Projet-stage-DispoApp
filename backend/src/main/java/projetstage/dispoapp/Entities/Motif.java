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
@Table(name = "motif")
public class Motif implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_motif;
    @Column(name = "libelle_motif")
    private String libelle;
    @Column(name = "id_categorie")
    private Long idCategorie;


}
