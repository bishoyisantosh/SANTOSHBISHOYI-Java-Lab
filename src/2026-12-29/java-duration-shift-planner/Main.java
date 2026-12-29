import java.time.*;
public class Main { public static void main(String[] args) { var start=LocalTime.parse(args.length>0?args[0]:"09:15"); var end=LocalTime.parse(args.length>1?args[1]:"17:45"); var d=Duration.between(start,end); System.out.println("Minutes: "+d.toMinutes()); System.out.println("Hours: "+d.toHoursPart()+", minutes: "+d.toMinutesPart()); } }
