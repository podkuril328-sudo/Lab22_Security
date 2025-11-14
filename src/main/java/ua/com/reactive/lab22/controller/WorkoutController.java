package ua.com.reactive.lab22.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.lab22.entity.Workout;
import ua.com.reactive.lab22.service.WorkoutService;

@RestController
@RequestMapping("/workout")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @GetMapping
    public Flux<Workout> getAll() {
        return workoutService.getAll();
    }

    @GetMapping("/{id}")
    public Mono<Workout> getById(@PathVariable Long id) {
        return workoutService.getById(id);
    }

    @PostMapping
    public Mono<Workout> create(@RequestBody Workout workout) {
        return workoutService.create(workout);
    }

    @PutMapping("/{id}")
    public Mono<Workout> update(@PathVariable Long id, @RequestBody Workout workout) {
        return workoutService.update(id, workout);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return workoutService.delete(id);
    }
}
