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
//@Table(name = "direction")
public class Direction implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Integer id_direction;
    @Column(name = "nom_direction")
    private String nom;
    @Column(name = "libelle")
    private String libelle;
    @Column(name = "id_departement")
    private int departement;

//    @OneToMany(mappedBy = "direction")
 //   private List<Employé> employés;
}
