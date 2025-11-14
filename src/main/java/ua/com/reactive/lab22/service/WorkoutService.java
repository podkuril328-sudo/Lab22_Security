package ua.com.reactive.lab22.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.lab22.entity.Workout;
import ua.com.reactive.lab22.repository.WorkoutRepository;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public Flux<Workout> getAll() {
        return workoutRepository.findAll();
    }

    public Mono<Workout> getById(Long id) {
        return workoutRepository.findById(id);
    }

    public Mono<Workout> create(Workout workout) {
        return workoutRepository.save(workout);
    }

    public Mono<Workout> update(Long id, Workout workout) {
        return workoutRepository.findById(id)
                .flatMap(existing -> {
                    existing.setTitle(workout.getTitle());
                    existing.setDuration(workout.getDuration());
                    return workoutRepository.save(existing);
                });
    }

    public Mono<Void> delete(Long id) {
        return workoutRepository.deleteById(id);
    }
}
