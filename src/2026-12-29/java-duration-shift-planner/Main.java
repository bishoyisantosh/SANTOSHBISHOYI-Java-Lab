import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class Main {
    public static void main(String[] args) {
        try {
            var start = LocalTime.parse(args.length > 0 ? args[0] : "09:15");
            var end = LocalTime.parse(args.length > 1 ? args[1] : "17:45");
            // An earlier end is tomorrow. Equal times mean a zero-length shift.
            var shift = Duration.between(start, end);
            if (end.isBefore(start)) {
                shift = shift.plusDays(1);
            }
            System.out.println("Minutes: " + shift.toMinutes());
            System.out.println("Hours: " + shift.toHoursPart() + ", minutes: " + shift.toMinutesPart());
        } catch (DateTimeParseException ex) {
            System.err.println("Enter valid 24-hour times such as 09:15 and 17:45.");
            System.exit(1);
        }
    }
}
