package projetstage.dispoapp.Controllers;

import projetstage.dispoapp.Entities.Employé;
import projetstage.dispoapp.Repositories.EmployéRepository;
import projetstage.dispoapp.Services.EmployéService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/employes")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployéController {
    @Autowired
    private EmployéService employéService;
    @Autowired
    private EmployéRepository employéRepository;

    @GetMapping
    public List<Employé> getAllEmployes() {
        return employéService.getAllEmployes();
    }

   @GetMapping("/{id}")
   public Employé getOneEmploye(@PathVariable Long id) {
       return employéService.getEmployeById(id);
    }


//    @PostMapping("/all")
//    public void saveUser(@RequestBody Employé user) {
//      EmployéService.saveEmployé(user);
//    }
    @PostMapping
    public Employé createEmploye(@RequestBody Employé employe) {
        try {
            return employéService.saveEmployé(employe);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur lors de l'enregistrement de l'employe", e);
        }
    }
        
    @DeleteMapping("/{id}")
    public void deleteEmploye(@PathVariable Long id) {
        employéService.deleteEmploye(id);
    }

    @PutMapping
    public Employé modifierEmploye(@RequestBody Employé employe) {
        return employéService.modifierEmploye(employe);
    }
}
