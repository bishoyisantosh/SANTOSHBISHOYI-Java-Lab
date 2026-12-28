import java.nio.file.*;
public class Main { public static void main(String[] args) { Path input = Paths.get("school/./labs/../records/report.txt"); System.out.println(input.normalize()); } }