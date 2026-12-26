// Santosh Bishoyi | SANTOSHBISHOYI Java Lab

public class Main {
    
    public static void main(String[] args) {
        String part = args.length > 0 ? args[0] : "0,3";
        String replacement = args.length > 1 ? args[1] : "IT";
        String[] range = part.split(",");
        StringBuilder s = new StringBuilder("LAB-OLD-01");
        s.replace(Integer.parseInt(range[0]), Integer.parseInt(range[1]), replacement);
        System.out.println(s);
    }
}
