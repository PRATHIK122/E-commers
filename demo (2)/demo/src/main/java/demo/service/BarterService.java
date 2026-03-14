package demo.service;

import demo.model.BarterRequest;
import demo.repository.BarterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarterService {

    private final BarterRepository barterRepository;

    public BarterService(BarterRepository barterRepository) {
        this.barterRepository = barterRepository;
    }

    public List<BarterRequest> getAllRequests() {
        return barterRepository.findAll();
    }

    public BarterRequest createRequest(BarterRequest request) {
        return barterRepository.save(request);
    }

}