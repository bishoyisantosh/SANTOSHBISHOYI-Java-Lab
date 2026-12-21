public class Main {
  static class Budget {
    private int balance;
    Budget(int initial) { balance = initial; }
    boolean spend(int amount) {
      if (amount < 0 || amount > balance) return false;
      balance -= amount;
      return true;
    }
    int balance() { return balance; }
  }
  public static void main(String[] args) {
    int initial = args.length == 0 ? 12 : Integer.parseInt(args[0]);
    int amount = args.length == 0 ? 8 : Integer.parseInt(args[1]);
    Budget b = new Budget(initial);
    System.out.println((b.spend(amount) ? "Accepted" : "Rejected") + "; balance " + b.balance());
  }
}
