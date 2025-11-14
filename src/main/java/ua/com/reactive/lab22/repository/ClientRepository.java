package ua.com.reactive.lab22.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.reactive.lab22.entity.Client;

public interface ClientRepository extends ReactiveCrudRepository<Client, Long> {
}
