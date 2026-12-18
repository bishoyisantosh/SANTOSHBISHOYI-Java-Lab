public class Main {
  static boolean leap(int year) {
    return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
  }
  public static void main(String[] args) {
    System.out.println(leap(2028));
  }
}
