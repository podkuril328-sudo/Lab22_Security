package ua.com.reactive.lab22.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.lab22.entity.Client;
import ua.com.reactive.lab22.repository.ClientRepository;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Flux<Client> getAll() {
        return clientRepository.findAll();
    }

    public Mono<Client> getById(Long id) {
        return clientRepository.findById(id);
    }

    public Mono<Client> create(Client client) {
        return clientRepository.save(client);
    }

    public Mono<Client> update(Long id, Client client) {
        return clientRepository.findById(id)
                .flatMap(existing -> {
                    existing.setFullname(client.getFullname());
                    existing.setAge(client.getAge());
                    return clientRepository.save(existing);
                });
    }

    public Mono<Void> delete(Long id) {
        return clientRepository.deleteById(id);
    }
}
