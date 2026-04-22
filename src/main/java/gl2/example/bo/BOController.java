package gl2.example.bo;

import gl2.example.shared.Sale;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bo")
@CrossOrigin("*")
public class BOController {

    private final BOService service = new BOService();

    public BOController() throws Exception {
    }

    @PostMapping("/{boId}/sale")
    public String addSale(@PathVariable String boId, @RequestBody Sale sale) throws Exception {
        service.addSale(boId, sale);
        return "SALE_ADDED_" + boId;
    }

    @GetMapping("/{boId}/unsynced")
    public List<String> unsynced(@PathVariable String boId) throws Exception {
        return service.getUnsynced(boId);
    }

    @PostMapping("/{boId}/sync")
    public String sync(@PathVariable String boId) throws Exception {
        service.sync(boId);
        return "SYNCED_" + boId;
    }
}