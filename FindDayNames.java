import java.util.Calendar;
import java.util.Scanner;

public class FindDayNames {
    public static String FindDay(int month, int day,int year){
        Calendar cal = Calendar.getInstance();
        cal.set(year, month-1,day);

        String[] days = {
                "SUNDAY",
                "MONDAY",
                "TUESDAY",
                "WEDNESDAY",
                "THURSDAY",
                "FRIDAY",
                "SATURDAY"
        };
        int dayofwork = cal.get(Calendar.DAY_OF_WEEK);
        return days[dayofwork -1];
        // 1 = sunday, 2= monday

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();
        int day = sc.nextInt();
        int year = sc.nextInt();
        System.out.println(FindDay(month,day,year));

    }
}
