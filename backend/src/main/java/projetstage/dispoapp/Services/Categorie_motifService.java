package projetstage.dispoapp.Services;

import projetstage.dispoapp.Entities.Categorie_motif;
import projetstage.dispoapp.Repositories.Categorie_motifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Categorie_motifService {
    @Autowired
    private Categorie_motifRepository categorie_MotifRepository;

    public List<Categorie_motif> getAllCategoriesMotif() {
        return categorie_MotifRepository.findAll();
    }

    public Categorie_motif getCategoryMotifById(Long id) {
        return categorie_MotifRepository.findById(id).orElse(null);
    }

    public void deleteCategoryMotif(Long id) {
        categorie_MotifRepository.deleteById(id);
    }
}
