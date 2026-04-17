package nextoo.academy.weathersport.config;

import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.error.CallApiFailException;
import nextoo.academy.weathersport.error.FailHotDayException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import static org.springframework.http.HttpStatus.FORBIDDEN;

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

}
