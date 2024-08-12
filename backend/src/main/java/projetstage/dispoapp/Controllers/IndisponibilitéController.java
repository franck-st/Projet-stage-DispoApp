package projetstage.dispoapp.Controllers;

import projetstage.dispoapp.Entities.Indisponibilité;
import projetstage.dispoapp.Services.IndisponibilitéService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/absences")
@CrossOrigin(origins = "http://localhost:4200")
public class IndisponibilitéController {

        @Autowired
        private IndisponibilitéService indisponibilitéService;

        @GetMapping
        public List<Indisponibilité> getAllIndisponibilités() {
            return indisponibilitéService.getAllIndisponibilités();
        }

        @GetMapping("/{id}")
        public ResponseEntity<Indisponibilité> getIndisponibilitéById(@PathVariable Long id) {
            Indisponibilité indisponibilité = indisponibilitéService.getIndisponibilitéById(id);
            if (indisponibilité == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(indisponibilité);
        }

        @PostMapping 
        public Indisponibilité createAbsence(@RequestBody Indisponibilité indisponibilité) {
            try {
                return indisponibilitéService.saveIndisponibilité(indisponibilité);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur lors de l'enregistrement de l'absence", e);
            }
        }

        @PutMapping
        public  Indisponibilité indisponibilité(@RequestBody Indisponibilité indisponibilité){
            return indisponibilitéService.updateIndisponibilité(indisponibilité);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<?> deleteIndisponibilité(@PathVariable Long id) {
            indisponibilitéService.deleteIndisponibilité(id);
            return ResponseEntity.ok().build();
        }

}

