package projetstage.dispoapp.Repositories;

import projetstage.dispoapp.Entities.Employé;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployéRepository  extends JpaRepository<Employé, Long> {
}
