// Santosh Bishoyi | SANTOSHBISHOYI Java Lab
import java.util.ArrayDeque;
import java.util.Deque;
public class Main {
    
    public static void main(String[] args) {
        String item = args.length > 0 ? args[0] : "Text";
        int n = args.length > 1 ? Integer.parseInt(args[1]) : 0;
        Deque<String> undo = new ArrayDeque<>();
        undo.push("Line"); undo.push("Circle"); undo.push(item);
        for (int i = 0; i < n && !undo.isEmpty(); i++) undo.pop();
        System.out.println("Top first: " + (undo.isEmpty() ? "empty" : String.join(", ", undo)));
    }
}
