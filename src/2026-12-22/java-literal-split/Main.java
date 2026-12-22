public class Main {
  public static void main(String[] args) {
    String mode = args.length == 0 ? "wildcard" : args[0];
    String text = args.length == 0 ? "lab.notes.txt" : args[1];
    String pattern = mode.equals("literal dot") ? java.util.regex.Pattern.quote(".") : ".";
    String[] parts = text.split(pattern);
    System.out.println("Parts: " + java.util.Arrays.toString(parts) + " | Count: " + parts.length);
  }
}
