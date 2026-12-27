// Santosh Bishoyi | SANTOSHBISHOYI Java Lab

public class Main {
    static class R implements AutoCloseable {
        final String name;
        R(String name) { this.name = name; System.out.println("Open " + name); }
        public void close() { System.out.println("Close " + name); }
    }
    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 2;
        boolean fail = args.length > 1 && args[1].equals("yes");
        try (R a = new R("A"); R b = new R("B"); R c = n == 3 ? new R("C") : null) {
            System.out.println("Work");
            if (fail) { System.out.println("Throw"); throw new RuntimeException("sample"); }
        } catch (RuntimeException e) { System.out.println("Catch"); }
        System.out.println("Done");
    }
}
