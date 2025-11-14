package ua.com.reactive.lab22.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.lab22.entity.Trainer;
import ua.com.reactive.lab22.service.TrainerService;

@RestController
@RequestMapping("/trainer")
@RequiredArgsConstructor
public class TrainerController {

    private final TrainerService trainerService;

    @GetMapping
    public Flux<Trainer> getAll() {
        return trainerService.getAll();
    }

    @GetMapping("/{id}")
    public Mono<Trainer> getById(@PathVariable Long id) {
        return trainerService.getById(id);
    }

    @PostMapping
    public Mono<Trainer> create(@RequestBody Trainer trainer) {
        return trainerService.create(trainer);
    }

    @PutMapping("/{id}")
    public Mono<Trainer> update(@PathVariable Long id, @RequestBody Trainer trainer) {
        return trainerService.update(id, trainer);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return trainerService.delete(id);
    }
}
