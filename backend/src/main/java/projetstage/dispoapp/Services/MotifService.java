package projetstage.dispoapp.Services;

import projetstage.dispoapp.Entities.Motif;
import projetstage.dispoapp.Repositories.MotifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotifService {

    @Autowired
    private MotifRepository motifRepository;

    public List<Motif> getAllMotifs() {
        return motifRepository.findAll();
    }

    public Motif getMotifById(Long id) {
        return motifRepository.findById(id).orElse(null);
    }

    public void deleteMotif(Long id) {
        motifRepository.deleteById(id);
    }

    public List<Motif> getMotifsByCategorieId(Long id_categorie) {
        return motifRepository.findByidCategorie(id_categorie);
    }

}
