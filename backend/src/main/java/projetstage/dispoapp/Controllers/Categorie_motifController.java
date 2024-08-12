package projetstage.dispoapp.Controllers;

import projetstage.dispoapp.Entities.Categorie_motif;
import projetstage.dispoapp.Services.Categorie_motifService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoriesmotif")
@CrossOrigin(origins = "http://localhost:4200")
public class Categorie_motifController {

    @Autowired
    private Categorie_motifService categorie_MotifService;

    @GetMapping
    public List<Categorie_motif> getAllCategoriesMotif() {
        return categorie_MotifService.getAllCategoriesMotif();
    }

    @GetMapping("/{id}")
    public Categorie_motif getCategoryMotifById(@PathVariable Long id) {
        return categorie_MotifService.getCategoryMotifById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteCategoryMotif(@PathVariable Long id) {
        categorie_MotifService.deleteCategoryMotif(id);
    }
}
