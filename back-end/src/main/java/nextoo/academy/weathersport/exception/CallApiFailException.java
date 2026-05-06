package nextoo.academy.weathersport.exception;

public class CallApiFailException extends RuntimeException {
    public CallApiFailException(final String message) {
        super(message);
    }
}
