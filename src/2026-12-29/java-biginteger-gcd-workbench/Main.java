import java.math.BigInteger;
public class Main { public static void main(String[] args) { var a=new BigInteger(args.length>0?args[0]:"12345678901234567890"); var b=new BigInteger(args.length>1?args[1]:"9876543210"); System.out.println("GCD: "+a.gcd(b)); } }
