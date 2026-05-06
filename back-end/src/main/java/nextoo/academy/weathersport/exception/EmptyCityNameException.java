package nextoo.academy.weathersport.exception;

public class EmptyCityNameException extends RuntimeException {
    public EmptyCityNameException(final String message) {
        super(message);
    }
}
