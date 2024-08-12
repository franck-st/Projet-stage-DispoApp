package projetstage.dispoapp.Controllers;



import projetstage.dispoapp.Entities.Direction;
import projetstage.dispoapp.Entities.Employé;
import projetstage.dispoapp.Repositories.EmployéRepository;
import projetstage.dispoapp.Services.DirectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/directions")
@CrossOrigin(origins = "http://localhost:4200")
public class DirectionController {

    @Autowired
    private DirectionService directionService;
    @GetMapping
    public List<Direction> getAlldirections() {
        return directionService.getAllDirections();
    }

}
