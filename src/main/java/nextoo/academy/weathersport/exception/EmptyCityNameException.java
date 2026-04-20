package nextoo.academy.weathersport.exception;

public class EmptyCityNameException extends RuntimeException {
    public EmptyCityNameException(String message) {
        super(message);
    }
}
