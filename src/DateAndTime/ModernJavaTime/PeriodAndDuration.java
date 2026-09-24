package DateAndTime.ModernJavaTime;
//Period represents a date-based amount of time: years, months and days.

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class PeriodAndDuration {
    public static void main(String[] args) {

        System.out.println("~~~~~~~ Period ~~~~~~~");

        LocalDate today = LocalDate.now();
        LocalDate exam = LocalDate.of(2030,6,10);
        Period period = Period.between(today,exam);
        System.out.println(period.getYears());
        System.out.println(period.getMonths());
        System.out.println(period.getDays());

        LocalDate subscriptionStarts =
                LocalDate.of(2026,1,1);
        LocalDate now = LocalDate.now();
        Period activeFor = Period.between(subscriptionStarts,now);
        System.out.println(activeFor.getYears()+"-Years");
        System.out.println(activeFor.getMonths()+"-Months");
        System.out.println(activeFor.getDays()+"-Days");

        Period p = Period.ofYears(5);
        System.out.println(p.getYears());
        LocalDate result = now.plus(p);
        System.out.println(result);

        LocalDate result2 = now.minus(p);
        System.out.println(result2);

        Period pp = Period.of(15,3,5);
        LocalDate result3 = now.plus(pp);
        System.out.println(result3);

        LocalDate birth = LocalDate.of(2008,6,10);
        Period age = Period.between(birth,now);
        System.out.println(age.getYears());
        System.out.println(age.getMonths());
        System.out.println(age.getDays());


        System.out.println("~~~~~~~ Duration ~~~~~~~");

        Duration d1 = Duration.ofHours(5);
        Duration d2 = Duration.ofMinutes(30);
        Duration d3 = Duration.ofSeconds(10);

        Duration d4 = Duration.ofHours(6)
                .plusMinutes(30)
                .plusSeconds(28);
        System.out.println(d4);

        LocalTime time = LocalTime.now();
        LocalTime movie = LocalTime.of(8,32,0);
        Duration duration = Duration.between(time,movie);
        System.out.println(duration.toHours());
        System.out.println(duration.toMinutes());
        System.out.println(duration.toSeconds());


    }
}
