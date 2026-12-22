public class Main {
  public static void main(String[] args) {
    int value = args.length == 0 ? 7 : Integer.parseInt(args[0]);
    int width = args.length == 0 ? 3 : Integer.parseInt(args[1]);
    System.out.println(String.format(java.util.Locale.ROOT, "LAB-%0" + width + "d", value));
  }
}
