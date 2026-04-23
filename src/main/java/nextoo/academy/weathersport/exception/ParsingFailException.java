package nextoo.academy.weathersport.exception;

public class ParsingFailException extends RuntimeException {
    public ParsingFailException(final String message) {
        super(message);
    }
}
