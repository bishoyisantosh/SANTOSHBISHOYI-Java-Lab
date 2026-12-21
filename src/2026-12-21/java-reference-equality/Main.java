public class Main {
  public static void main(String[] args) {
    String mode = args.length == 0 ? "new" : args[0];
    String a = new String("Lab");
    String b = mode.equals("alias") ? a : new String(mode.equals("different") ? "Desk" : "Lab");
    System.out.println("==: " + (a == b) + " | equals: " + a.equals(b));
  }
}
