package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.InvalidLengthException;

public abstract class Disc extends Media {
    private String director;
    private int length;

    public String getDirector() { return director; }
    public int getLength()      { return length; }

    public Disc(String title) {
        super(title);
    }

    public Disc(String title, String category, float cost)
            throws InvalidCostException {
        super(title, category, cost);
    }

    public Disc(String title, String category, String director, float cost)
            throws InvalidCostException {
        super(title, category, cost);
        this.director = director;
    }

    public Disc(String title, String category, String director,
                int length, float cost)
            throws InvalidCostException, InvalidLengthException {
        super(title, category, cost);
        if (length <= 0) {
            throw new InvalidLengthException(
                "ERROR: Disc length must be positive, got " + length);
        }
        this.director = director;
        this.length   = length;
    }
}
