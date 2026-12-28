import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/** Compare ordered quantities with aggregated goods receipts, using synthetic TSV data. */
public class ReceiptMatch {
    record Line(String sku, long quantity) {}
    record Match(String sku, long ordered, long received, String status) {}

    static List<Line> read(Path path) throws java.io.IOException {
        List<String> rows = Files.readAllLines(path);
        if (rows.isEmpty() || !rows.get(0).equals("sku\tquantity"))
            throw new IllegalArgumentException("Expected sku and quantity TSV headers");
        List<Line> lines = new ArrayList<>();
        for (int i = 1; i < rows.size(); i++) {
            String[] parts = rows.get(i).split("\t", -1);
            if (parts.length != 2) throw new IllegalArgumentException("Malformed line " + (i + 1));
            lines.add(new Line(parts[0], Long.parseLong(parts[1])));
        }
        return lines;
    }

    static String sku(Line line) {
        String sku = line.sku().strip().toUpperCase(Locale.ROOT);
        if (!sku.matches("[A-Z0-9-]{1,30}") || line.quantity() <= 0)
            throw new IllegalArgumentException("Invalid SKU or quantity");
        return sku;
    }

    static List<Match> match(List<Line> orders, List<Line> receipts) {
        Map<String, Long> ordered = new TreeMap<>(), received = new TreeMap<>();
        for (Line line : orders) {
            if (ordered.putIfAbsent(sku(line), line.quantity()) != null)
                throw new IllegalArgumentException("Duplicate order line: " + line.sku());
        }
        for (Line line : receipts) received.merge(sku(line), line.quantity(), Math::addExact);
        Set<String> skus = new TreeSet<>(ordered.keySet());
        skus.addAll(received.keySet());
        List<Match> result = new ArrayList<>();
        for (String sku : skus) {
            long o = ordered.getOrDefault(sku, 0L), r = received.getOrDefault(sku, 0L);
            String status = o == 0 ? "UNORDERED" : r == o ? "MATCHED" : r > o ? "EXCESS" : "SHORT";
            result.add(new Match(sku, o, r, status));
        }
        return result;
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) throw new IllegalArgumentException("Usage: java ReceiptMatch.java orders.tsv receipts.tsv");
            System.out.println("SKU           Ordered  Received  Status");
            for (Match row : match(read(Path.of(args[0])), read(Path.of(args[1]))))
                System.out.printf("%-13s %-8d %-9d %s%n", row.sku(), row.ordered(), row.received(), row.status());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(2);
        }
    }
}
