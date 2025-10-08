package exceptions;

/** Thrown when a track search yields no results. */
public class TrackNotFoundException extends Exception {
    public TrackNotFoundException(String message) {
        super(message);
    }
}
