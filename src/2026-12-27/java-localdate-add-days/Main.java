// Santosh Bishoyi | SANTOSHBISHOYI Java Lab
import java.time.LocalDate;
public class Main {
    
    public static void main(String[] args) {
        String day = args.length > 0 ? args[0] : "2026-02-27";
        long days = args.length > 1 ? Long.parseLong(args[1]) : 1;
        System.out.println(LocalDate.parse(day).plusDays(days));
    }
}
