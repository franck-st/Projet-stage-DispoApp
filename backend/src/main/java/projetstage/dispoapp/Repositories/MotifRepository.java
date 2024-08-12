package projetstage.dispoapp.Repositories;

import projetstage.dispoapp.Entities.Motif;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MotifRepository extends JpaRepository<Motif, Long> {
    List<Motif> findByidCategorie(Long id_categorie);
}
