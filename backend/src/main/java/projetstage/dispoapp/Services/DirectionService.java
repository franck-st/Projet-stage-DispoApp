package projetstage.dispoapp.Services;

import projetstage.dispoapp.Entities.Direction;
import projetstage.dispoapp.Repositories.DirectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DirectionService {
    @Autowired
    private DirectionRepository directionRepository;

    public List<Direction> getAllDirections() {
        return directionRepository.findAll();
    }

    public Direction getDirectionById(Integer id) {
        return directionRepository.findById(id).orElse(null);
    }

    public void deleteDirection(Integer id) {
        directionRepository.deleteById(id);
    }
}
