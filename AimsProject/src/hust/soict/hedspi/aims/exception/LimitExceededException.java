package hust.soict.hedspi.aims.exception;

/**
 * Thrown when the number of items in the cart reaches its maximum limit.
 */
public class LimitExceededException extends Exception {
    public LimitExceededException(String message) {
        super(message);
    }
}
