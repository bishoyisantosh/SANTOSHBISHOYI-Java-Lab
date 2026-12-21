public class Main {
  public static void main(String[] args) {
    String text = args.length == 0 ? "Lab" : args[0];
    System.out.println("UTF-16 units: " + text.length() + " | Code points: " + text.codePointCount(0, text.length()));
  }
}
