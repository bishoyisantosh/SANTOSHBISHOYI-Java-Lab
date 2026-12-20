public class Main {
  public static void main(String[] args) {
    int target = Integer.parseInt(args[0]);
    int[] a = {4, 9, 13, 18, 24, 31, 42};
    int left = 0, right = a.length - 1, found = -1;
    while (left <= right) {
      int mid = (left + right) / 2;
      if (a[mid] == target) { found = mid; break; }
      if (a[mid] < target) left = mid + 1;
      else right = mid - 1;
    }
    System.out.println(found < 0 ? "Not found" : "Index: " + found);
  }
}
