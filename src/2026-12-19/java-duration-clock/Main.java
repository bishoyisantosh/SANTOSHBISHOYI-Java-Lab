import java.util.Locale;
public class Main {
  public static void main(String[] args) {
    int s = Integer.parseInt(args[0]);
    System.out.printf(Locale.ROOT, "%02d:%02d:%02d%n", s / 3600, (s / 60) % 60, s % 60);
  }
}
