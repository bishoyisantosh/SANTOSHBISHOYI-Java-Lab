import java.time.LocalDateTime;
import java.util.List;

public class BookingCheckTest {
    static BookingCheck.Booking b(String id, String room, String start, String end) {
        return new BookingCheck.Booking(id, room, LocalDateTime.parse("2026-12-28T" + start),
                LocalDateTime.parse("2026-12-28T" + end));
    }
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    static void rejects(Runnable operation) {
        try { operation.run(); } catch (IllegalArgumentException e) { return; }
        throw new AssertionError("Expected invalid input rejection");
    }
    public static void main(String[] args) {
        var a = b("A", "LAB", "09:00", "12:00");
        var c = b("C", "LAB", "10:00", "11:00");
        var d = b("D", "LAB", "10:30", "11:30");
        var e = b("E", "LAB", "12:00", "13:00");
        var f = b("F", "OTHER", "10:00", "11:00");
        check(BookingCheck.conflicts(List.of(f, e, c, a, d)).size() == 3);
        check(BookingCheck.conflicts(List.of(a, e, f)).isEmpty());
        check(BookingCheck.conflicts(List.of()).isEmpty());
        rejects(() -> BookingCheck.conflicts(List.of(a, a)));
        rejects(() -> BookingCheck.conflicts(List.of(b("X", "LAB", "12:00", "12:00"))));
        rejects(() -> BookingCheck.conflicts(List.of(b("X", "", "10:00", "11:00"))));
        System.out.println("PASS: nested overlaps, adjacency, separate rooms, empty, duplicate, zero duration, missing room");
    }
}
