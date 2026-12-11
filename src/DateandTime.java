import java.time.*;
import java.time.temporal.*;
public class DateandTime {
    public static void main(String[] args) {
        LocalDate date=LocalDate.now();
        LocalDate After=date.plusDays(10);
        LocalDate Before=date.minusDays(5);
        long Days=ChronoUnit.DAYS.between(Before, After);
        System.out.println("Current Date: "+date);
        System.out.println("After 10 Days: "+After);
        System.out.println("Before 5 Days: "+Before);
        System.out.println("Days Between: "+Days);
    }
    
}
