package demo.controller;

import demo.model.BarterRequest;
import demo.service.BarterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barter")
@CrossOrigin
public class BarterController {

    private final BarterService barterService;

    public BarterController(BarterService barterService) {
        this.barterService = barterService;
    }

    // Get all barter requests
    @GetMapping
    public List<BarterRequest> getRequests() {
        return barterService.getAllRequests();
    }

    // Create barter request
    @PostMapping
    public BarterRequest createRequest(@RequestBody BarterRequest request) {
        return barterService.createRequest(request);
    }
}