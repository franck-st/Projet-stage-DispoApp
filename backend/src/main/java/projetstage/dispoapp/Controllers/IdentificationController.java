package projetstage.dispoapp.Controllers;

import projetstage.dispoapp.Entities.Identification;
import projetstage.dispoapp.Services.IdentificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/identifications")
@CrossOrigin(origins = "http://localhost:4200")
public class IdentificationController {
    @Autowired
    private IdentificationService identificationService;

    @GetMapping
    public List<Identification> getAllIdentifications() {

        return identificationService.getAllIdentifications();
    }

    @GetMapping("/{id}")
    public Identification getIdentificationById(@PathVariable Long id) {
        Identification identification = identificationService.getIdentificationById(id);
        if (identification != null) {
            return identification;
        }
        return null;
    }

    @PutMapping
    private Identification changeIdentification(@RequestBody Identification identification){
        return identificationService.modifierAbsence(identification);
    }

}
