package ua.com.reactive.lab22.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.reactive.lab22.entity.Trainer;

public interface TrainerRepository extends ReactiveCrudRepository<Trainer, Long> {
}
