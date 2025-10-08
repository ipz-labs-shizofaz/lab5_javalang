package music;

/**
 * Jazz track
 */
public class JazzTrack extends Composition {

    private final boolean improvised;

    public JazzTrack(String title, String artist, int durationSeconds, boolean improvised) {
        super(title, artist, durationSeconds, Genre.JAZZ);
        this.improvised = improvised;
    }

    public boolean isImprovised() {
        return improvised;
    }

    @Override
    public String toString() {
        return super.toString() + (improvised ? " (improv)" : "");
    }
}
