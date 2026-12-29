import java.util.regex.*;
public class Main { public static void main(String[] args) { String s=args.length>0?args[0]:"PC-482"; Matcher m=Pattern.compile("(?<type>[A-Z]{2})-(?<id>\\d{3})").matcher(s); System.out.println(m.matches()?"type="+m.group("type")+", id="+m.group("id"):"Expected AA-123 format"); } }
