public class Main {
  public static void main(String[] args) {
    String mode = args.length == 0 ? "success" : args[0];
    StringBuilder trace = new StringBuilder("try");
    try {
      if (mode.equals("failure")) throw new IllegalStateException("Practice failure");
    } catch (IllegalStateException e) {
      trace.append(" → catch");
    } finally {
      trace.append(" → finally");
    }
    System.out.println(trace.append(" → after"));
  }
}
