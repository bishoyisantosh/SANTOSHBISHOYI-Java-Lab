// Santosh Bishoyi | SANTOSHBISHOYI Java Lab

public class Main {
    
    public static void main(String[] args) {
        int start = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        boolean stop = args.length < 2 || args[1].equals("yes");
        StringBuilder trace = new StringBuilder();
        switch (start) {
            case 1: trace.append("A "); if (stop) break;
            case 2: trace.append("B "); if (stop) break;
            case 3: trace.append("C "); break;
            default: throw new IllegalArgumentException("Choose 1, 2 or 3");
        }
        System.out.println(trace.toString().trim());
    }
}
