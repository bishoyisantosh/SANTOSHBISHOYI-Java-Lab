import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

/** Detect overlapping bookings within each room. End times are exclusive. */
public class BookingCheck {
    record Booking(String id, String room, LocalDateTime start, LocalDateTime end) {}
    record Conflict(String first, String second, String room) {}

    static List<Booking> read(Path path) throws IOException {
        List<String> rows = Files.readAllLines(path);
        if (rows.isEmpty() || !rows.get(0).equals("id\troom\tstart\tend"))
            throw new IllegalArgumentException("Expected id, room, start, end TSV columns");
        List<Booking> bookings = new ArrayList<>();
        for (int i = 1; i < rows.size(); i++) {
            String[] p = rows.get(i).split("\t", -1);
            if (p.length != 4) throw new IllegalArgumentException("Malformed line " + (i + 1));
            bookings.add(new Booking(p[0].strip(), p[1].strip().toUpperCase(Locale.ROOT),
                LocalDateTime.parse(p[2]), LocalDateTime.parse(p[3])));
        }
        return bookings;
    }

    static List<Conflict> conflicts(List<Booking> bookings) {
        Set<String> ids = new HashSet<>();
        Map<String,List<Booking>> rooms = new TreeMap<>();
        for (Booking b : bookings) {
            if (b.id().isBlank() || !ids.add(b.id()) || b.room().isBlank() || !b.start().isBefore(b.end()))
                throw new IllegalArgumentException("Invalid or duplicate booking: " + b.id());
            rooms.computeIfAbsent(b.room(), k -> new ArrayList<>()).add(b);
        }
        List<Conflict> found = new ArrayList<>();
        rooms.forEach((room, items) -> {
            items.sort(Comparator.comparing(Booking::start).thenComparing(Booking::id));
            for (int i = 0; i < items.size(); i++) {
                Booking a = items.get(i);
                for (int j = i + 1; j < items.size() && items.get(j).start().isBefore(a.end()); j++)
                    found.add(new Conflict(a.id(), items.get(j).id(), room));
            }
        });
        return found;
    }

    public static void main(String[] args) {
        try {
            if (args.length != 1) throw new IllegalArgumentException("Usage: java BookingCheck.java bookings.tsv");
            List<Conflict> found = conflicts(read(Path.of(args[0])));
            System.out.println("Overlapping booking pairs: " + found.size());
            for (Conflict c : found) System.out.printf("%s: %s overlaps %s%n", c.room(), c.first(), c.second());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(2);
        }
    }
}
