package ua.com.reactive.lab22.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.lab22.entity.Client;
import ua.com.reactive.lab22.service.ClientService;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public Flux<Client> getAll() {
        return clientService.getAll();
    }

    @GetMapping("/{id}")
    public Mono<Client> getById(@PathVariable Long id) {
        return clientService.getById(id);
    }

    @PostMapping
    public Mono<Client> create(@RequestBody Client client) {
        return clientService.create(client);
    }

    @PutMapping("/{id}")
    public Mono<Client> update(@PathVariable Long id, @RequestBody Client client) {
        return clientService.update(id, client);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return clientService.delete(id);
    }
}
