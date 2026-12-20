public class Main {
  public static void main(String[] args) {
    int a = Integer.parseInt(args[0]), b = Integer.parseInt(args[1]);
    try { System.out.println("Quotient: " + (a / b)); }
    catch (ArithmeticException e) { System.out.println("Error: division by zero"); }
  }
}
