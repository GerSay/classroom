package gs.tech.userservice.model.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

/**
 * DTO for {@link gs.tech.userservice.model.entity.User}
 */
public record UserDto(UUID id, String name, String lastname, String patronym, String email, boolean active,
                      String phoneNumber, LocalDate birthday) implements Serializable {
}