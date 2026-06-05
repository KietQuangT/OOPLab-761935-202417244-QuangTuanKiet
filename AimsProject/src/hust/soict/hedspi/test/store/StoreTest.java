package hust.soict.hedspi.test.store;

import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.InvalidLengthException;
import hust.soict.hedspi.aims.exception.MediaNotInListException;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        // Create a new store
        Store store = new Store();

        // Create new DVDs
        DigitalVideoDisc dvd1=null;
		try {
			dvd1 = new DigitalVideoDisc("The Lion King",
			        "Animation", "Roger Allers", 87, 19.95f);
		} catch (InvalidCostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvalidLengthException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        DigitalVideoDisc dvd2=null;
		try {
			dvd2 = new DigitalVideoDisc("Star Wars",
			        "Science Fiction", "George Lucas", 87, 24.95f);
		} catch (InvalidCostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvalidLengthException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        DigitalVideoDisc dvd3=null;
		try {
			dvd3 = new DigitalVideoDisc("Aladin",
			        "Animation", 18.99f);
		} catch (InvalidCostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // Add DVDs to store
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);

        // Print store contents
        store.print();

        // Remove one DVD
        try {
			store.removeMedia(dvd2);
		} catch (MediaNotInListException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // Print store again
        store.print();
    }
}
