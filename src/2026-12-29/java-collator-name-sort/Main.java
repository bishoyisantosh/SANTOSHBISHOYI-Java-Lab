import java.text.Collator; import java.util.*;
public class Main { public static void main(String[] args) { Locale locale=Locale.forLanguageTag(args.length>0?args[0]:"en"); var names=new ArrayList<>(List.of("Åsa","Ana","Änne","Zoë","Omar","Émile")); names.sort(Collator.getInstance(locale)); names.forEach(System.out::println); } }
