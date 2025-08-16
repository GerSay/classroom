package gs.tech.userservice.exception;

import java.util.UUID;

public class UserNotFoundException extends BasicAppException {

    public UserNotFoundException(UUID id) {
        super("User not found by id: " + id);
    }

    @Override
    public String displayMessage() {
        return "Пользователь не найден";
    }
}
