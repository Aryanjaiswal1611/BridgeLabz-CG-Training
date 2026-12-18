import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day = 28;
        int month = 2;
        int year = 2024;

        int daysInMonth;
        boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

        if (month == 2) {
            daysInMonth = isLeap ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else {
            daysInMonth = 31;
        }

        int nextDay = day;
        int nextMonth = month;
        int nextYear = year;

        if (day < daysInMonth) {
            nextDay = day + 1;
        } else {
            nextDay = 1;
            if (month < 12) {
                nextMonth = month + 1;
            } else {
                nextMonth = 1;
                nextYear = year + 1;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d%n", nextDay, nextMonth, nextYear);

        int hour = 3;
        int minute = 30;

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n", hour, minute, angle);

        sc.close();
    }
}
