package album;

import exceptions.InvalidDurationRangeException;
import exceptions.TrackNotFoundException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import music.Composition;
import music.Genre;

/**
 * Album — holds compositions and provides operations like duration calculation,
 * sorting, searching, and saving.
 */
public class Album {

    private final String name;
    private final List<Composition> tracks;

    public Album(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Album name required");
        }
        this.name = name.trim();
        this.tracks = new ArrayList<>();
    }

    public void add(Composition c) {
        if (c == null) {
            throw new IllegalArgumentException("Composition cannot be null");
        }
        tracks.add(c);
    }

    public List<Composition> getTracks() {
        // return copy to avoid external modification
        return new ArrayList<>(tracks);
    }

    public int totalDurationSeconds() {
        int sum = 0;
        for (Composition t : tracks) {
            sum += t.getDurationSeconds();
        }
        return sum;
    }

    public String totalDurationFormatted() {
        int s = totalDurationSeconds();
        int m = s / 60;
        int sec = s % 60;
        return String.format("%d:%02d", m, sec);
    }

    /**
     * Sorts tracks by genre (grouped). Stable order preserved inside groups.
     */
    public void sortByGenre() {
        // order genres by enum declaration
        Map<Genre, Integer> order = new HashMap<>();
        int i = 0;
        for (Genre g : Genre.values()) {
            order.put(g, i++);
        }
        tracks.sort(Comparator.comparingInt(t -> order.getOrDefault(t.getGenre(), Integer.MAX_VALUE)));
    }

    /**
     * Finds tracks whose durationSeconds in [minSeconds, maxSeconds].
     *
     * @throws InvalidDurationRangeException if min > max or negative.
     * @throws TrackNotFoundException if no matches found.
     */
    public List<Composition> findByDurationRange(int minSeconds, int maxSeconds)
            throws InvalidDurationRangeException, TrackNotFoundException {
        if (minSeconds < 0 || maxSeconds < 0) {
            throw new InvalidDurationRangeException("Durations must be >= 0");
        }
        if (minSeconds > maxSeconds) {
            throw new InvalidDurationRangeException("min > max");
        }
        List<Composition> res = new ArrayList<>();
        for (Composition t : tracks) {
            int d = t.getDurationSeconds();
            if (d >= minSeconds && d <= maxSeconds) {
                res.add(t);
            }
        }
        if (res.isEmpty()) {
            throw new TrackNotFoundException("No tracks in the specified duration range");
        }
        return res;
    }

    /**
     * Writes a simple textual representation of the album to disk.
     */
    public void writeToDisk(String filePath) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(filePath))) {
            w.write("Album: " + name);
            w.newLine();
            w.write("Total duration: " + totalDurationFormatted());
            w.newLine();
            w.write("Tracks:");
            w.newLine();
            int idx = 1;
            for (Composition t : tracks) {
                w.write(String.format("%2d. %s", idx++, t.toString()));
                w.newLine();
            }
        }
    }
}
