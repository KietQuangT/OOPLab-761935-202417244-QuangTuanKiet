package hust.soict.hedspi.aims.exception;

/**
 * Thrown when a disc/track is created with a non-positive length.
 */
public class InvalidLengthException extends Exception {
    public InvalidLengthException(String message) {
        super(message);
    }
}
