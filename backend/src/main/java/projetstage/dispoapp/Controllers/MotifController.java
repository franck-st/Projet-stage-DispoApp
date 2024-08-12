package projetstage.dispoapp.Controllers;

import projetstage.dispoapp.Entities.Motif;
import projetstage.dispoapp.Services.MotifService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/motifs")
@CrossOrigin(origins = "http://localhost:4200")
public class MotifController {
    @Autowired
    private MotifService motifService;

    @GetMapping
    public List<Motif> getAllMotifs() {
        return motifService.getAllMotifs();
    }

    @GetMapping("/categorie/{id_categorie}")
    public List<Motif> getMotifsByCategorieId(@PathVariable Long id_categorie) {
        return motifService.getMotifsByCategorieId(id_categorie);
    }

    @GetMapping("/{id}")
    public Motif getMotifById(@PathVariable Long id) {
        return motifService.getMotifById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteMotif(@PathVariable Long id) {
        motifService.deleteMotif(id);
    }
}
