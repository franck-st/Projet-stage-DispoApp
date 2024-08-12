package projetstage.dispoapp.Services;

import projetstage.dispoapp.Entities.Identification;
import projetstage.dispoapp.Repositories.IdentificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IdentificationService {
    @Autowired
    private IdentificationRepository identificationRepository;

    public List<Identification> getAllIdentifications() {
        return identificationRepository.findAll();
    }

    public Identification getIdentificationById(Long id) {
        return identificationRepository.findById(id).orElse(null);
    }

    public Identification modifierAbsence(Identification identification) {
        return identificationRepository.save(identification);
    }


}
