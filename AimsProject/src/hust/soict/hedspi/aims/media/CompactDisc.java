package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.InvalidLengthException;
import hust.soict.hedspi.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private List<Track> tracks = new ArrayList<>();

    public String getArtist() { return artist; }

    public CompactDisc(String title, String artist) {
        super(title);
        this.artist = artist;
    }

    public CompactDisc(String title, String category, float cost)
            throws InvalidCostException {
        super(title, category, cost);
    }

    public CompactDisc(String title, String category, float cost, String artist)
            throws InvalidCostException {
        super(title, category, cost);
        this.artist = artist;
    }

    public CompactDisc(String title, String category,
                       String director, float cost, String artist)
            throws InvalidCostException {
        super(title, category, director, cost);
        this.artist = artist;
    }

    public CompactDisc(String title, String category, String director,
                       int length, float cost, String artist)
            throws InvalidCostException, InvalidLengthException {
        super(title, category, director, length, cost);
        this.artist = artist;
    }

    /** Returns total length from tracks (overrides Disc.getLength()). */
    @Override
    public int getLength() {
        int total = 0;
        for (Track t : tracks) total += t.getLength();
        return total;
    }

    public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
            System.out.println("Track added: " + track.getTitle());
        } else {
            System.out.println("Track already exists in CD!");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track removed: " + track.getTitle());
        } else {
            System.out.println("Track not found in CD!");
        }
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            for (Track track : tracks) {
                track.play();   // PlayerException propagates up
            }
        } else {
            throw new PlayerException("ERROR: CD length is non-positive!");
        }
    }

    @Override
    public String toString() {
        return "CD - " + this.getId() + " - " + this.getTitle()
                + " - " + this.getCategory()
                + " - " + this.getDirector()
                + " - " + this.getLength()
                + " - " + this.getArtist()
                + ": " + this.getCost() + " $";
    }
}
