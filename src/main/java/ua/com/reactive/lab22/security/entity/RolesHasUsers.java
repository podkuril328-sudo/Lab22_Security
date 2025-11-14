package ua.com.reactive.lab22.security.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table("roles_has_users")
public class RolesHasUsers {

    @Id
    private Long id;

    private Long role_id;
    private Long user_id;
}
