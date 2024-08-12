package projetstage.dispoapp.Controllers;

import projetstage.dispoapp.Entities.Departement;
import projetstage.dispoapp.Services.DepartementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/departements")
public class DepartementController {
    @Autowired
    private DepartementService departementService;

    @GetMapping("")
    public ResponseEntity<List<Departement>> getAllDepartements() {
        List<Departement> departements = departementService.getAllDepartements();
        return new ResponseEntity<>(departements, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departement> getDepartementById(@PathVariable Long id) {
        Optional<Departement> departement = departementService.getDepartementById(id);
        if (departement.isPresent()) {
            return new ResponseEntity<>(departement.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartement(@PathVariable Long id) {
        if (departementService.deleteDepartement(id)) {
            return new ResponseEntity<>("Departement deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Departement not found", HttpStatus.NOT_FOUND);
    }
}
