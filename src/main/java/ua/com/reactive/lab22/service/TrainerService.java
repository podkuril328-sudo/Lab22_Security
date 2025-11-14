package ua.com.reactive.lab22.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.lab22.entity.Trainer;
import ua.com.reactive.lab22.repository.TrainerRepository;

@Service
@RequiredArgsConstructor
public class TrainerService {

    private final TrainerRepository trainerRepository;

    public Flux<Trainer> getAll() {
        return trainerRepository.findAll();
    }

    public Mono<Trainer> getById(Long id) {
        return trainerRepository.findById(id);
    }

    public Mono<Trainer> create(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    public Mono<Trainer> update(Long id, Trainer trainer) {
        return trainerRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(trainer.getName());
                    existing.setSpecialization(trainer.getSpecialization());
                    return trainerRepository.save(existing);
                });
    }

    public Mono<Void> delete(Long id) {
        return trainerRepository.deleteById(id);
    }
}
