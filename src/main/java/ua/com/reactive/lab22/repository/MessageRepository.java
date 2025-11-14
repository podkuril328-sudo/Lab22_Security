package ua.com.reactive.lab22.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.reactive.lab22.entity.Message;

public interface MessageRepository extends ReactiveCrudRepository<Message, Long> {
}
