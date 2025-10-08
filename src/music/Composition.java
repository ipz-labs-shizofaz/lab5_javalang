package music;

/**
 * Base class for a music composition.
 */
public abstract class Composition {

    private final String title;
    private final String artist;
    private final int durationSeconds; // > 0
    private final Genre genre;

    public Composition(String title, String artist, int durationSeconds, Genre genre) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title required");
        }
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist required");
        }
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be > 0");
        }
        if (genre == null) {
            throw new IllegalArgumentException("Genre required");
        }

        this.title = title.trim();
        this.artist = artist.trim();
        this.durationSeconds = durationSeconds;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public Genre getGenre() {
        return genre;
    }

    public String durationFormatted() {
        int m = durationSeconds / 60;
        int s = durationSeconds % 60;
        return String.format("%02d:%02d", m, s);
    }

    @Override
    public String toString() {
        return String.format("%s - %s [%s] (%s)", artist, title, genre, durationFormatted());
    }
}
