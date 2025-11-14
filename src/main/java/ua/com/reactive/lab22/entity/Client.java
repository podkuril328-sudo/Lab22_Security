package ua.com.reactive.lab22.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
public class Client {
    @Id
    private Long id;
    private String fullname;
    private Integer age;

    public Client(String fullname, Integer age) {
        this.fullname = fullname;
        this.age = age;
    }
}
