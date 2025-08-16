package gs.tech.userservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import static gs.tech.userservice.exception.ApiError.handle;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(BasicAppException.class)
    public ResponseEntity<ApiError> handleBasicAppException(BasicAppException e) {
        log.error(e.getMessage() + "\n" + e.getStackTrace());
        return handle(e, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
