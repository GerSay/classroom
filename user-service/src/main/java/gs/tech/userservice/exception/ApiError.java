package gs.tech.userservice.exception;

import java.util.UUID;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Slf4j
@Getter
public class ApiError {
    private final UUID id;
    private final String message;

    private ApiError(String message) {
        this.id = UUID.randomUUID();
        this.message = message;
    }

    public static ResponseEntity<ApiError> handle(Exception ex, HttpStatus status) {
        return handle(ex, status, null);
    }

    public static ResponseEntity<ApiError> handle(Exception ex, HttpStatus status, String customMessage) {
        String errorMessage = (ex instanceof BasicAppException)
                ? ((BasicAppException) ex).displayMessage()
                : (customMessage != null ? customMessage : ex.getMessage());

        ApiError apiError = new ApiError(errorMessage);
        log.error("API error occurred, id={}, message={}", apiError.id, errorMessage, ex);

        return ResponseEntity.status(status).body(apiError);
    }
}
