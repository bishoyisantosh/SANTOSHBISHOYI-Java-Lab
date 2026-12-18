public class Main {
  static boolean palindrome(String word) {
    String s = word.toLowerCase(java.util.Locale.ROOT);
    return s.equals(new StringBuilder(s).reverse().toString());
  }
  public static void main(String[] args) {
    System.out.println(palindrome("level"));
  }
}
