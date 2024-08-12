package projetstage.dispoapp.Services;

import projetstage.dispoapp.Entities.Employé;
import projetstage.dispoapp.Repositories.EmployéRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployéService {

    @Autowired
    private EmployéRepository employéRepository;

    public List<Employé> getAllEmployes() {
        return employéRepository.findAll();
    }


    public Employé saveEmployé(Employé employe) {
    try {
        return employéRepository.save(employe);
    } catch (Exception e) {
        throw new RuntimeException("Erreur lors de l'enregistrement de l'employe");
    }

    }

    public Employé getEmployeById(Long id) {
        return employéRepository.findById(id).orElse(null);
    }

    public void deleteEmploye(Long id) {
        employéRepository.deleteById(id);
    }

    public Employé modifierEmploye(Employé employe) {
        return employéRepository.save(employe);
    }

}
