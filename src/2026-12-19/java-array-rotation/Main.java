import java.util.Arrays;
public class Main {
  public static void main(String[] args) {
    int[] a = {4, 7, 9, 12};
    int k = Integer.parseInt(args[0]) % a.length;
    int[] result = new int[a.length];
    for (int i = 0; i < a.length; i++) result[i] = a[(i + k) % a.length];
    System.out.println(Arrays.toString(result));
  }
}
