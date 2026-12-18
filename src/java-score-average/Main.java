public class Main {
  static double average(int a, int b, int c) {
    return (a + b + c) / 3.0;
  }
  public static void main(String[] args) {
    System.out.printf(java.util.Locale.ROOT, "%.2f%n", average(75, 80, 85));
  }
}
