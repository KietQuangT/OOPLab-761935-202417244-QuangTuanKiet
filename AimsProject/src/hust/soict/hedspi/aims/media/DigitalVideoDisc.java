package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.InvalidLengthException;
import hust.soict.hedspi.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {

    public DigitalVideoDisc(String title) {
        super(title);
    }

    public DigitalVideoDisc(String title, String category, float cost)
            throws InvalidCostException {
        super(title, category, cost);
    }

    public DigitalVideoDisc(String title, String category,
                            String director, float cost)
            throws InvalidCostException {
        super(title, category, director, cost);
    }

    public DigitalVideoDisc(String title, String category,
                            String director, int length, float cost)
            throws InvalidCostException, InvalidLengthException {
        super(title, category, director, length, cost);
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing DVD: " + this.getTitle());
            System.out.println("DVD length: " + this.getLength());
        } else {
            throw new PlayerException("ERROR: DVD length is non-positive!");
        }
    }

    @Override
    public String toString() {
        return "DVD - " + this.getId() + " - " + this.getTitle()
                + " - " + this.getCategory()
                + " - " + this.getDirector()
                + " - " + this.getLength()
                + ": " + this.getCost() + " $";
    }
}
