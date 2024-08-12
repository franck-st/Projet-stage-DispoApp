package projetstage.dispoapp.Entities;

import projetstage.dispoapp.Enum.Sexe;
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
@Table(name = "employe")
public class Employé implements Serializable {

    @Id
    private long matricule;
    @Column(name = "nom")
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "sexe")
    private String sexe;
    //    @Column(name = "id_structure")
    //    private int structure;
    @Column(name = "direction")
    private int direction;

    @Column(name = "localite")
    private String localite;

    @Column(name = "conges")
    private int conges;


 //   @ManyToOne
 //   @JoinColumn(name = "id_direction")
 ///   private Direction direction;

    //@Transient
    //private String nom_direction;


 //   public static Employé save(Employé employé) {
       // return employé;
 //   }
}
