// Santosh Bishoyi | SANTOSHBISHOYI Java Lab

public class Main {
    
    public static void main(String[] args) {
        int b = args.length > 0 ? Integer.parseInt(args[0]) : 100;
        int d = args.length > 1 ? Integer.parseInt(args[1]) : 1;
        System.out.println("int: " + (b + d));
        System.out.println("long: " + ((long) b + d));
    }
}
