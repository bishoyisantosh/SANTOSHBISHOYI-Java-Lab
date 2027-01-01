import java.util.BitSet;
public class BitSetCapacityTracker { public static void main(String[] args) { BitSet b=new BitSet(12); b.set(1); b.set(4); b.set(8); System.out.println("Occupied: "+b.cardinality()); System.out.println("Free: "+(12-b.cardinality())); } }
