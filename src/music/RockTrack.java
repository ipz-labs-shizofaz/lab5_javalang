package music;

/**
 * Rock track
 */
public class RockTrack extends Composition {

    private final boolean guitarSolo;

    public RockTrack(String title, String artist, int durationSeconds, boolean guitarSolo) {
        super(title, artist, durationSeconds, Genre.ROCK);
        this.guitarSolo = guitarSolo;
    }

    public boolean hasGuitarSolo() {
        return guitarSolo;
    }

    @Override
    public String toString() {
        return super.toString() + (guitarSolo ? " (guitar solo)" : "");
    }
}
