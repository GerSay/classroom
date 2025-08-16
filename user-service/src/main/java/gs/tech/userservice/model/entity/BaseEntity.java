package gs.tech.userservice.model.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Persistable;

@Getter
@Setter
@MappedSuperclass
@EqualsAndHashCode(of = "id")
public abstract class BaseEntity implements Persistable<UUID> {
    @Id
    @GeneratedValue
    protected UUID id;

    @Override
    public boolean isNew() {
        return id == null;
    }
}