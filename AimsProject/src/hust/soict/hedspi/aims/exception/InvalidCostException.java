package hust.soict.hedspi.aims.exception;

/**
 * Thrown when a media item is created or updated with a negative cost.
 */
public class InvalidCostException extends Exception {
    public InvalidCostException(String message) {
        super(message);
    }
}
