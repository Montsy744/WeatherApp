package nextoo.academy.weathersport.error;

public class CallApiFailException extends RuntimeException {
    public CallApiFailException(String message) {
        super(message);
    }
}
