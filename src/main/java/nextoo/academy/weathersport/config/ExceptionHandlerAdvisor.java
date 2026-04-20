package nextoo.academy.weathersport.config;

import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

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

    @ExceptionHandler({FailHotDayException.class})
    public ResponseEntity<Object> handleFailHotDayException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({DataEmptyException.class})
    public ResponseEntity<Object> handleDataEmptyException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({CityNameDataException.class})
    public ResponseEntity<Object> handleCityNameDataException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({NotIntegerException.class})
    public ResponseEntity<Object> handleNotIntegerException(final Exception ex, final WebRequest request){
        log.error(ex.getMessage(), ex);
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

}
