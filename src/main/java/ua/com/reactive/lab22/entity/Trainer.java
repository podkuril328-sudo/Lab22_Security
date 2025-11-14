package ua.com.reactive.lab22.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@Table("trainers")
public class Trainer {

    @Id
    private Long id;

    @Column("full_name")
    private String name;

    private String specialization;

    public Trainer(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }
}
