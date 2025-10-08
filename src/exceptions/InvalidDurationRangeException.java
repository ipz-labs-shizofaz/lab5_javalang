package exceptions;

/** Thrown when min > max or values are invalid. */
public class InvalidDurationRangeException extends IllegalArgumentException {
    public InvalidDurationRangeException(String msg) { super(msg); }
}
