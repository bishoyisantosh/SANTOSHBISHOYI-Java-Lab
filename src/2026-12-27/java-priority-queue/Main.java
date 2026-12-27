// Santosh Bishoyi | SANTOSHBISHOYI Java Lab
import java.util.*;
public class Main {
    
    public static void main(String[] args) {
        int val = args.length > 0 ? Integer.parseInt(args[0]) : 7;
        int count = args.length > 1 ? Integer.parseInt(args[1]) : 1;
        PriorityQueue<Integer> q = new PriorityQueue<>();
        q.add(2); q.add(4); q.add(6); q.add(val);
        List<String> removed = new ArrayList<>();
        for (int i = 0; i < count && !q.isEmpty(); i++) removed.add(q.poll().toString());
        List<String> remaining = new ArrayList<>();
        while (!q.isEmpty()) remaining.add(q.poll().toString());
        System.out.println("Removed: " + String.join(", ", removed));
        System.out.println("Remaining: " + (remaining.isEmpty() ? "empty" : String.join(", ", remaining)));
    }
}
