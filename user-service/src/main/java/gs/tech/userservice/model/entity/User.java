package gs.tech.userservice.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(name = "user")
@Entity
public class User extends BaseEntity {
    private String name;
    private String lastname;
    private String patronym;
    private String email;
    private boolean active;
    private String phoneNumber;
    private LocalDate birthday;
}
