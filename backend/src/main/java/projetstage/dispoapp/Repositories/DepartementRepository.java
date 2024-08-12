package projetstage.dispoapp.Repositories;

import projetstage.dispoapp.Entities.Departement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartementRepository extends JpaRepository<Departement, Long> {
}
