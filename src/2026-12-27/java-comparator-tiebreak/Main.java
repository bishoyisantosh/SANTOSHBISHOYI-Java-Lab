// Santosh Bishoyi | SANTOSHBISHOYI Java Lab
import java.util.*;
public class Main {
    static class Device { final String id; final int score; Device(String id,int score){this.id=id;this.score=score;} String id(){return id;} int score(){return score;} }
    public static void main(String[] args) {
        String s = args.length > 0 ? args[0] : "asc";
        String t = args.length > 1 ? args[1] : "desc";
        List<Device> a = new ArrayList<>(List.of(new Device("C",80),new Device("A",65),new Device("B",80),new Device("D",50)));
        Comparator<Device> score = Comparator.comparingInt(Device::score);
        if (s.equals("desc")) score = score.reversed();
        Comparator<String> id = t.equals("desc") ? Comparator.reverseOrder() : Comparator.naturalOrder();
        a.sort(score.thenComparing(Device::id,id));
        for (Device d : a) System.out.println(d.id()+": "+d.score());
    }
}
