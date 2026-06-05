package hust.soict.hedspi.aims.exception;

/**
 * Thrown when trying to remove a media that does not exist in the list.
 */
public class MediaNotInListException extends Exception {
    public MediaNotInListException(String message) {
        super(message);
    }
}
