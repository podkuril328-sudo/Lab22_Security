package ua.com.reactive.lab22.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
public class Workout {
    @Id
    private Long id;
    private String title;
    private Integer duration;

    public Workout(String title, Integer duration) {
        this.title = title;
        this.duration = duration;
    }
}
