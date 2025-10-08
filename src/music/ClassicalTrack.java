package music;

/**
 * Classical track
 */
public class ClassicalTrack extends Composition {

    private final String composer;

    public ClassicalTrack(String title, String artist, int durationSeconds, String composer) {
        super(title, artist, durationSeconds, Genre.CLASSICAL);
        this.composer = (composer == null) ? "" : composer.trim();
    }

    public String getComposer() {
        return composer;
    }

    @Override
    public String toString() {
        return super.toString() + (composer.isEmpty() ? "" : " (composer: " + composer + ")");
    }
}
