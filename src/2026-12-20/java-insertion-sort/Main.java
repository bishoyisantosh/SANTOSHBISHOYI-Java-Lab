import java.util.Arrays;
public class Main {
  public static void main(String[] args) {
    int[] a = {Integer.parseInt(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2])};
    for (int i = 1; i < a.length; i++) {
      int x = a[i], j = i - 1;
      while (j >= 0 && a[j] > x) { a[j+1] = a[j]; j--; }
      a[j+1] = x;
    }
    System.out.println(Arrays.toString(a));
  }
}
