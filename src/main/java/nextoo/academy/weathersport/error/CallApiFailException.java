package nextoo.academy.weathersport.error;

public class CallApiFailException extends RuntimeException {
    public CallApiFailException(final String message) {
        super(message);
    }
}
