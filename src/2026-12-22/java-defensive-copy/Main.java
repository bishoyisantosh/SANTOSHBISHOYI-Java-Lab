public class Main {
  public static void main(String[] args) {
    String mode = args.length == 0 ? "shared" : args[0];
    int value = args.length == 0 ? 8 : Integer.parseInt(args[1]);
    int[] original = {3, 5};
    int[] stored = mode.equals("clone") ? original.clone() : original;
    original[0] = value;
    System.out.println("Original: " + original[0] + " | Stored: " + stored[0]);
  }
}
