// Santosh Bishoyi | SANTOSHBISHOYI Java Lab
import java.util.*;
public class Main {
    enum Day { MON, TUE, WED, THU, FRI }
    public static void main(String[] args) {
        Day add = Day.valueOf(args.length > 0 ? args[0] : "FRI");
        Day remove = Day.valueOf(args.length > 1 ? args[1] : "TUE");
        EnumSet<Day> days = EnumSet.of(Day.MON, Day.TUE);
        days.add(add); days.remove(remove);
        StringJoiner out = new StringJoiner(", ");
        for (Day d : days) out.add(d.name());
        System.out.println(days.isEmpty() ? "empty" : out.toString());
    }
}
