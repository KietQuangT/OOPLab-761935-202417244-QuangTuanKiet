package hust.soict.hedspi.test.cart;
import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.InvalidLengthException;
import hust.soict.hedspi.aims.exception.LimitExceededException;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
public class CartTest {
    public static void main(String[] args) {
        //Create a new cart
        Cart cart = new Cart();

        //Create new dvd objects and add them to the cart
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
        try {
			cart.addMedia(dvd1);
		} catch (LimitExceededException e) {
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
        try {
			cart.addMedia(dvd2);
		} catch (LimitExceededException e) {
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
        try {
			cart.addMedia(dvd3);
		} catch (LimitExceededException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        //Test the print method
        cart.print();

        //To-do: Test the search methods here
    }
}
