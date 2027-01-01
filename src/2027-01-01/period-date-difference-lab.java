import java.time.*;
public class PeriodDateDifferenceLab { public static void main(String[] args) { LocalDate a=LocalDate.of(2026,11,20), b=LocalDate.of(2027,1,1); Period p=Period.between(a,b); System.out.println(p.getMonths()+" months, "+p.getDays()+" days"); System.out.println("Total days: "+java.time.temporal.ChronoUnit.DAYS.between(a,b)); } }
