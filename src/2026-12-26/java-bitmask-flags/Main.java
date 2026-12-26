// Santosh Bishoyi | SANTOSHBISHOYI Java Lab
import java.util.ArrayList;
import java.util.List;
public class Main {
    
    public static void main(String[] args) {
        int base = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        int flag = args.length > 1 ? Integer.parseInt(args[1]) : 2;
        int m = base | flag;
        List<String> active = new ArrayList<>();
        if ((m & 1) != 0) active.add("Read");
        if ((m & 2) != 0) active.add("Edit");
        if ((m & 4) != 0) active.add("Print");
        String bits = String.format("%3s", Integer.toBinaryString(m)).replace(' ', '0');
        System.out.println("Mask " + m + " (" + bits + "): " + (active.isEmpty() ? "none" : String.join(", ", active)));
    }
}
