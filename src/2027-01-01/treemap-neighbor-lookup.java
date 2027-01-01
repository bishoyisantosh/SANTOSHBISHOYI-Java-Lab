import java.util.*;
public class TreeMapNeighborLookup { public static void main(String[] args) { NavigableMap<Integer,String> m=new TreeMap<>(); m.put(101,"Lab A"); m.put(105,"Lab B"); m.put(112,"Library"); int q=108; System.out.println("floor: "+m.floorEntry(q)); System.out.println("ceiling: "+m.ceilingEntry(q)); } }
