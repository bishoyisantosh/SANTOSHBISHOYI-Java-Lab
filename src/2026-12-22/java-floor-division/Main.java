public class Main {
  public static void main(String[] args) {
    int a = args.length == 0 ? -7 : Integer.parseInt(args[0]);
    int b = args.length == 0 ? 3 : Integer.parseInt(args[1]);
    System.out.println("/ : " + a / b + " | floorDiv: " + Math.floorDiv(a, b));
  }
}
