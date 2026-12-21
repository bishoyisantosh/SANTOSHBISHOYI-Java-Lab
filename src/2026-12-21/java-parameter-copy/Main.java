public class Main {
  static void change(int x, int[] array, int delta) {
    x += delta;
    array[0] += delta;
  }
  public static void main(String[] args) {
    int x = args.length == 0 ? 5 : Integer.parseInt(args[0]);
    int delta = args.length == 0 ? 3 : Integer.parseInt(args[1]);
    int[] array = {x};
    change(x, array, delta);
    System.out.println("Primitive after call: " + x + " | Array element after call: " + array[0]);
  }
}
