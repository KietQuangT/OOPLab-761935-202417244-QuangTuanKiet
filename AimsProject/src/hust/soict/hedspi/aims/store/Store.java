package hust.soict.hedspi.aims.store;

import java.util.ArrayList;

import hust.soict.hedspi.aims.exception.MediaNotInListException;
import hust.soict.hedspi.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public ArrayList<Media> getItemsInStore() { return itemsInStore; }

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("The media has been added to the store.");
        } else {
            System.out.println("This media already exists in the store.");
        }
    }

    /**
     * Removes a media item from the store.
     * @throws MediaNotInListException if the media is not found in the store.
     */
    public void removeMedia(Media media) throws MediaNotInListException {
        if (!itemsInStore.contains(media)) {
            throw new MediaNotInListException(
                "ERROR: Media '" + media.getTitle() + "' is not in the store.");
        }
        itemsInStore.remove(media);
        System.out.println("The media has been removed from the store.");
    }

    public void print() {
        System.out.println("***********************STORE***********************");
        System.out.println("Items in the store:");
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i).toString());
        }
        System.out.println("***************************************************");
    }

    public Media fetchMedia(String title) {
        for (Media m : itemsInStore) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }
}
