import java.util.Scanner;

public class MonthlyCalendar {
    static String monthName(int m) {
        String[] names = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        return names[m - 1];
    }
    static boolean isLeapYear(int y) { return y % 400 == 0 || (y % 4 == 0 && y % 100 != 0); }
    static int daysInMonth(int m, int y) {
        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};
        return m == 2 && isLeapYear(y) ? 29 : days[m - 1];
    }
    static int firstDay(int m, int y) {
        int d = 1;
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0/4 - y0/100 + y0/400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        return (d + x + 31 * m0 / 12) % 7;
    }
    static void display(int m, int y) {
        System.out.println("      " + monthName(m) + " " + y);
        System.out.println(" Sun Mon Tue Wed Thu Fri Sat");
        int start = firstDay(m, y);
        for (int i = 0; i < start; i++) System.out.print("    ");
        for (int day = 1; day <= daysInMonth(m, y); day++) {
            System.out.printf("%4d", day);
            if ((start + day) % 7 == 0) System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month and year: ");
        int m = sc.nextInt(), y = sc.nextInt();
        if (m >= 1 && m <= 12 && y > 0) display(m, y);
        else System.out.println("Invalid month/year.");
        sc.close();
    }
}