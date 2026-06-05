package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.InvalidLengthException;
import hust.soict.hedspi.aims.exception.PlayerException;

public class Track implements Playable {
    private String title;
    private int length;

    public String getTitle() { return title; }
    public int getLength()   { return length; }

    /**
     * @throws InvalidLengthException if length is non-positive.
     */
    public Track(String title, int length) throws InvalidLengthException {
        if (length <= 0) {
            throw new InvalidLengthException(
                "ERROR: Track length must be positive, got " + length);
        }
        this.title  = title;
        this.length = length;
    }

    @Override
    public void play() throws PlayerException {
        // length is already guaranteed > 0 by constructor,
        // but we keep the guard for safety if length is set directly.
        if (this.length > 0) {
            System.out.println("Playing track: " + this.title);
            System.out.println("Track length: " + this.length);
        } else {
            throw new PlayerException("ERROR: Track length is non-positive!");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Track)) return false;
        Track other = (Track) o;
        return this.title.equalsIgnoreCase(other.title)
                && this.length == other.length;
    }

    @Override
    public int hashCode() {
        return 31 * title.toLowerCase().hashCode() + length;
    }
}
