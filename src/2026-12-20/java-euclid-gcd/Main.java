public class Main {
  public static void main(String[] args) {
    int a = Integer.parseInt(args[0]), b = Integer.parseInt(args[1]);
    while (b != 0) { int r = a % b; a = b; b = r; }
    System.out.println("GCD: " + a);
  }
}
