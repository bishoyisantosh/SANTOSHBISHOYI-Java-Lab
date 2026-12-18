public class Main {
  static int fee(int hours) {
    return hours <= 2 ? 20 : 20 + (hours - 2) * 10;
  }
  public static void main(String[] args) {
    System.out.println(fee(3));
  }
}
