package hust.soict.hedspi.aims.exception;

/**
 * Thrown when trying to add an author that already exists in a Book.
 */
public class AuthorAlreadyExistsException extends Exception {
    public AuthorAlreadyExistsException(String message) {
        super(message);
    }
}
