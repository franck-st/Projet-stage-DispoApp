package projetstage.dispoapp.Services;

import projetstage.dispoapp.Entities.Indisponibilité;
import projetstage.dispoapp.Repositories.IndisponibilitéRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IndisponibilitéService {
    @Autowired
    private IndisponibilitéRepository indisponibilitéRepository;

    public List<Indisponibilité> getAllIndisponibilités() {
        return indisponibilitéRepository.findAll();
    }

    public Indisponibilité getIndisponibilitéById(Long id) {
        return indisponibilitéRepository.findById(id).orElse(null);
    }

    public Indisponibilité saveIndisponibilité(Indisponibilité indisponibilité){
        try {
            return  this.indisponibilitéRepository.save(indisponibilité);
        } catch (Exception e){
            throw new RuntimeException("Erreur lors de l'enregistrement de l'absence");
        }
    }

    public Indisponibilité updateIndisponibilité(Indisponibilité indisponibilité){
        return  this.indisponibilitéRepository.save(indisponibilité);
    }

    public void deleteIndisponibilité(Long id) {
        indisponibilitéRepository.deleteById(id);
    }
}
