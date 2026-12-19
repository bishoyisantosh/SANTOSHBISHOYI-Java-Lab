public class Main {
  public static void main(String[] args) {
    int students = Integer.parseInt(args[0]);
    int capacity = Integer.parseInt(args[1]);
    System.out.println((students + capacity - 1) / capacity);
  }
}
