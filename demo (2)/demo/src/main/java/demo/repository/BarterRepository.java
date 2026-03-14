package demo.repository;

import demo.model.BarterRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarterRepository extends JpaRepository<BarterRequest, Long> {

}