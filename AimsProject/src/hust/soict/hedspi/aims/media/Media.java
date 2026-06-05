package hust.soict.hedspi.aims.media;

import java.util.Comparator;
import hust.soict.hedspi.aims.exception.InvalidCostException;

public abstract class Media implements Comparable<Media> {
    private static int nbMedia = 0;
    private int id;
    private String title;
    private String category;
    private float cost;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST =
            new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE =
            new MediaComparatorByCostTitle();

    public int getId()          { return id; }
    public String getTitle()    { return title; }
    public String getCategory() { return category; }
    public float getCost()      { return cost; }

    /** Constructor with title only – no cost constraint to validate. */
    public Media(String title) {
        this.title = title;
        nbMedia++;
        this.id = nbMedia;
    }

    /**
     * Constructor with cost.
     * @throws InvalidCostException if cost is negative.
     */
    public Media(String title, String category, float cost)
            throws InvalidCostException {
        if (cost < 0) {
            throw new InvalidCostException(
                "ERROR: Cost must be non-negative, got " + cost);
        }
        this.title = title;
        this.category = category;
        this.cost = cost;
        nbMedia++;
        this.id = nbMedia;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Sets a new cost.
     * @throws InvalidCostException if cost is negative.
     */
    public void setCost(float cost) throws InvalidCostException {
        if (cost < 0) {
            throw new InvalidCostException(
                "ERROR: Cost must be non-negative, got " + cost);
        }
        this.cost = cost;
    }

    public boolean isMatch(String title) {
        return this.getTitle().toLowerCase().contains(title.toLowerCase());
    }

    /**
     * Two Media objects are equal if they have the same title AND same cost.
     * Handles NullPointerException and ClassCastException.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Media)) return false;   // also handles null
        Media other = (Media) o;
        if (this.title == null || other.title == null) return false;
        return this.title.equalsIgnoreCase(other.title)
                && Float.compare(this.cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        int result = (title != null ? title.toLowerCase().hashCode() : 0);
        result = 31 * result + Float.hashCode(cost);
        return result;
    }

    /**
     * Natural ordering: compare by title first (case-insensitive),
     * then by cost ascending.
     * Consistent with equals(): if compareTo() == 0 then equals() is true.
     *
     * Handles NullPointerException: title is guaranteed non-null after
     * construction, but we guard defensively.
     * ClassCastException is prevented by the generic type <Media>.
     */
    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare to a null Media.");
        }
        // Compare by title first
        String t1 = (this.title  != null) ? this.title  : "";
        String t2 = (other.title != null) ? other.title : "";
        int titleCmp = t1.compareToIgnoreCase(t2);
        if (titleCmp != 0) return titleCmp;

        // If titles are equal, compare by cost ascending
        return Float.compare(this.cost, other.cost);
    }
}
