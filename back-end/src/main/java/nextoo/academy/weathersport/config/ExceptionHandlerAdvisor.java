package nextoo.academy.weathersport.config;

import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.Arrays;

@ControllerAdvice
@Slf4j
public class ExceptionHandlerAdvisor {

    @ExceptionHandler({Exception.class})
    public ResponseEntity<Object> handleGlobalException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler({CallApiFailException.class})
    public ResponseEntity<Object> handleCallApiFailException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({NotFoundException.class})
    public ResponseEntity<Object> handleNotFoundException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({EmptyCityNameException.class})
    public ResponseEntity<Object> handleCityNameDataException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleInvalidFormat(HttpMessageNotReadableException ex) {
        return ResponseEntity
                .badRequest()
                .body(String.format("Error : %s", ex.getMessage()));
    }

    @ExceptionHandler({ConflictException.class})
    public ResponseEntity<Object> handleConflictException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler({ParsingFailException.class})
    public ResponseEntity<Object> handleNotIntegerException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({FalseArgumentException.class})
    public ResponseEntity<Object> handleFalseArgumentException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String value = ex.getValue() instanceof String[] arr
                ? Arrays.toString(arr)
                : String.valueOf(ex.getValue());

        String message = String.format(
                "Valeur invalide '%s' pour le paramètre '%s'. Valeurs acceptées : %s",
                value,
                ex.getName(),
                Arrays.toString(WeatherType.values())
        );
        return ResponseEntity.badRequest().body(message);
    }

}
