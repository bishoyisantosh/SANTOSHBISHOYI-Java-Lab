public class Main {
  public static void main(String[] args) {
    int waiting = Integer.parseInt(args[0]), capacity = Integer.parseInt(args[1]);
    System.out.println("Remaining: " + Math.max(0, waiting - capacity));
  }
}
