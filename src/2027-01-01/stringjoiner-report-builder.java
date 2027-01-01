import java.util.StringJoiner;
public class StringJoinerReportBuilder { public static void main(String[] args) { StringJoiner j=new StringJoiner(" | ","[","]"); j.add("HTML").add("Java").add("Python"); System.out.println(j); } }
