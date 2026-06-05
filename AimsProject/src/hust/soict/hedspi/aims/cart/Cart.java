package hust.soict.hedspi.aims.cart;

import java.util.Collections;

import hust.soict.hedspi.aims.exception.LimitExceededException;
import hust.soict.hedspi.aims.exception.MediaNotInListException;
import hust.soict.hedspi.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private ObservableList<Media> itemsOrdered =
            FXCollections.observableArrayList();

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    /**
     * Adds a media item to the cart.
     * @throws LimitExceededException if the cart has reached MAX_NUMBERS_ORDERED.
     */
    public void addMedia(Media media) throws LimitExceededException {
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            throw new LimitExceededException(
                "ERROR: The number of media has reached its limit ("
                        + MAX_NUMBERS_ORDERED + ").");
        }
        if (!itemsOrdered.contains(media)) {
            itemsOrdered.add(media);
            System.out.println("The media has been added.");
        } else {
            System.out.println("The media is already in the cart.");
        }
    }

    /**
     * Removes a media item from the cart.
     * @throws MediaNotInListException if the media is not in the cart.
     */
    public void removeMedia(Media media) throws MediaNotInListException {
        if (!itemsOrdered.contains(media)) {
            throw new MediaNotInListException(
                "ERROR: Media '" + media.getTitle() + "' is not in the cart.");
        }
        itemsOrdered.remove(media);
        System.out.println("The media has been removed.");
    }

    public float totalCost() {
        float sum = 0;
        for (Media media : itemsOrdered) sum += media.getCost();
        return sum;
    }

    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString());
        }
        System.out.println("Total cost: " + totalCost());
        System.out.println("**************************************************");
    }

    public void searchById(int id) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println("Found: " + media.toString());
                found = true;
                break;
            }
        }
        if (!found) System.out.println("No match found for ID: " + id);
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.isMatch(title)) {
                System.out.println("Found: " + media.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No match found for title: " + title);
    }

    public void sortByTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
        System.out.println("Cart sorted by title.");
    }

    public void sortByCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
        System.out.println("Cart sorted by cost.");
    }

    public void empty() {
        itemsOrdered.clear();
    }

    public Media fetchMedia(String title) {
        for (Media m : itemsOrdered) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }
}
