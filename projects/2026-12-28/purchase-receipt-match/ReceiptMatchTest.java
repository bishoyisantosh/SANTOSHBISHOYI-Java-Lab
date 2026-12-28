import java.util.List;

public class ReceiptMatchTest {
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    static ReceiptMatch.Line line(String sku, long qty) { return new ReceiptMatch.Line(sku, qty); }
    static void rejects(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException | ArithmeticException e) { return; }
        throw new AssertionError("Expected invalid input rejection");
    }
    public static void main(String[] args) {
        var result = ReceiptMatch.match(List.of(line("a", 5), line("B", 3), line("C", 1)),
            List.of(line("A", 2), line("a", 3), line("B", 1), line("C", 2), line("D", 1)));
        check(result.stream().map(ReceiptMatch.Match::status).toList().equals(List.of("MATCHED", "SHORT", "EXCESS", "UNORDERED")));
        check(result.get(0).received() == 5);
        check(ReceiptMatch.match(List.of(), List.of()).isEmpty());
        rejects(() -> ReceiptMatch.match(List.of(line("A", 1), line("a", 2)), List.of()));
        rejects(() -> ReceiptMatch.match(List.of(line("A", 0)), List.of()));
        rejects(() -> ReceiptMatch.match(List.of(), List.of(line("#", 1))));
        rejects(() -> ReceiptMatch.match(List.of(), List.of(line("A", Long.MAX_VALUE), line("A", 1))));
        System.out.println("PASS: statuses, split receipts, empty, duplicates, zero, invalid SKU, overflow");
    }
}
