package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.hedspi.aims.exception.AuthorAlreadyExistsException;
import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.MediaNotInListException;

public class Book extends Media {
    private List<String> authors = new ArrayList<>();

    public List<String> getAuthors() { return authors; }

    public Book(String title) {
        super(title);
    }

    public Book(String title, String category, float cost)
            throws InvalidCostException {
        super(title, category, cost);
    }

    /**
     * Adds an author to the book.
     * @throws AuthorAlreadyExistsException if the author is already listed.
     */
    public void addAuthor(String authorName) throws AuthorAlreadyExistsException {
        if (authors.contains(authorName)) {
            throw new AuthorAlreadyExistsException(
                "ERROR: Author '" + authorName + "' is already in the list.");
        }
        authors.add(authorName);
        System.out.println("Author added: " + authorName);
    }

    /**
     * Removes an author from the book.
     * @throws MediaNotInListException if the author is not listed.
     */
    public void removeAuthor(String authorName) throws MediaNotInListException {
        if (!authors.contains(authorName)) {
            throw new MediaNotInListException(
                "ERROR: Author '" + authorName + "' is not in the list.");
        }
        authors.remove(authorName);
        System.out.println("Author removed: " + authorName);
    }

    @Override
    public String toString() {
        return "Book - " + this.getId() + " - " + this.getTitle()
                + " - " + this.getCategory()
                + " - " + this.getAuthors()
                + ": " + this.getCost() + " $";
    }
}
