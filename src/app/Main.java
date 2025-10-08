package app;

import album.Album;
import exceptions.InvalidDurationRangeException;
import exceptions.TrackNotFoundException;
import java.io.IOException;
import java.util.List;
import music.*;

/**
 * Lab5 Herasymchuk Danyil IO-33
 */
public class Main {

    public static void main(String[] args) {
        Album album = new Album("My Demo Album");

        // add some tracks
        album.add(new RockTrack("Breaking Dawn", "The Sparks", 220, true));
        album.add(new JazzTrack("Midnight Walk", "Blue Trio", 305, true));
        album.add(new ClassicalTrack("Prelude in C", "Orchestra X", 180, "J. S. Bach"));
        album.add(new RockTrack("Electric Heart", "The Sparks", 190, false));
        album.add(new JazzTrack("Easy Groove", "Blue Trio", 150, false));

        System.out.println("All tracks:");
        album.getTracks().forEach(System.out::println);

        System.out.println("\nTotal duration: " + album.totalDurationFormatted());

        album.sortByGenre();
        System.out.println("\nAfter sorting by genre:");
        album.getTracks().forEach(System.out::println);

        try {
            int min = 160, max = 220;
            System.out.printf("\nTracks between %d and %d seconds:\n", min, max);
            List<Composition> found = album.findByDurationRange(min, max);
            found.forEach(System.out::println);
        } catch (InvalidDurationRangeException | TrackNotFoundException e) {
            System.err.println("Search error: " + e.getMessage());
        }

        try {
            String outFile = "album.txt";
            album.writeToDisk(outFile);
            System.out.println("\nAlbum written to " + outFile);
        } catch (IOException e) {
            System.err.println("I/O error while writing album: " + e.getMessage());
        }
    }
}
