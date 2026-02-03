package servi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidGradeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleInvalidGrade(InvalidGradeException ex){
        return ex.getMessage();
    }
}