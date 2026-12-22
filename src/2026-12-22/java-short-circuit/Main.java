public class Main {
  static boolean called;
  static boolean second() { called = true; return true; }
  public static void main(String[] args) {
    boolean first = args.length == 0 ? true : Boolean.parseBoolean(args[0]);
    String op = args.length == 0 ? "&&" : args[1];
    boolean result = op.equals("&&") ? first && second() : first & second();
    System.out.println("Second evaluated: " + called + " | Result: " + result);
  }
}
