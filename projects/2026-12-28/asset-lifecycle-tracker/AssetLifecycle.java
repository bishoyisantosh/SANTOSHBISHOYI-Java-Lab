import java.nio.file.*;
import java.util.*;

/** Validate lifecycle events for fictional IT devices; rejected transitions leave state unchanged. */
public class AssetLifecycle {
    enum State { IN_STOCK, ASSIGNED, REPAIR, RETIRED }
    enum Action { REGISTER, ASSIGN, RETURN, SEND_REPAIR, FIX, RETIRE }
    record Event(String asset, Action action) {}
    record Outcome(String asset, Action action, String status, State state) {}

    static State next(State current, Action action) {
        if (current == null) return action == Action.REGISTER ? State.IN_STOCK : null;
        return switch (action) {
            case REGISTER -> null;
            case ASSIGN -> current == State.IN_STOCK ? State.ASSIGNED : null;
            case RETURN -> current == State.ASSIGNED ? State.IN_STOCK : null;
            case SEND_REPAIR -> current == State.IN_STOCK ? State.REPAIR : null;
            case FIX -> current == State.REPAIR ? State.IN_STOCK : null;
            case RETIRE -> current == State.IN_STOCK || current == State.REPAIR ? State.RETIRED : null;
        };
    }

    static List<Outcome> replay(List<Event> events) {
        Map<String, State> states = new HashMap<>();
        List<Outcome> outcomes = new ArrayList<>();
        for (Event event : events) {
            String id = event.asset().strip().toUpperCase(Locale.ROOT);
            if (!id.matches("AST-[0-9]{4}") || event.action() == null)
                throw new IllegalArgumentException("Invalid asset ID or action");
            State current = states.get(id), result = next(current, event.action());
            if (result != null) states.put(id, result);
            outcomes.add(new Outcome(id, event.action(), result == null ? "REJECTED" : "APPLIED", states.get(id)));
        }
        return outcomes;
    }

    static List<Event> read(Path path) throws java.io.IOException {
        List<String> lines = Files.readAllLines(path);
        if (lines.isEmpty() || !lines.get(0).equals("asset\taction"))
            throw new IllegalArgumentException("Expected asset and action TSV headers");
        List<Event> events = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String[] p = lines.get(i).split("\t", -1);
            if (p.length != 2) throw new IllegalArgumentException("Malformed line " + (i+1));
            events.add(new Event(p[0], Action.valueOf(p[1].strip().toUpperCase(Locale.ROOT))));
        }
        return events;
    }

    public static void main(String[] args) {
        try {
            if (args.length != 1) throw new IllegalArgumentException("Usage: java AssetLifecycle.java events.tsv");
            List<Outcome> events = replay(read(Path.of(args[0])));
            for (Outcome outcome : events)
                System.out.printf("%s %-12s %-8s %s%n", outcome.asset(), outcome.action(), outcome.status(),
                        outcome.state() == null ? "NOT REGISTERED" : outcome.state());
            System.out.println("Rejected events: " + events.stream().filter(e -> e.status().equals("REJECTED")).count());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(2);
        }
    }
}
