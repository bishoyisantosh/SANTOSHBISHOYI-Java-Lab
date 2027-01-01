import java.util.*;
public class NullSafeComparatorSort { public static void main(String[] args) { List<String> a=new ArrayList<>(Arrays.asList("Ravi",null,"aman","Kiran")); a.sort(Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)); System.out.println(a); } }
