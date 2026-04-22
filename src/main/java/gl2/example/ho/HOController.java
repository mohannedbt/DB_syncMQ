package gl2.example.ho;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ho")
@CrossOrigin("*")
public class HOController {

    private final HOService service = new HOService();

    @GetMapping("/all-sales")
    public List<String> getAll() throws Exception {
        return service.getAllSales();
    }

}