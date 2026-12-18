
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day = 28;
        int month = 2;
        int year = 2024;

        int daysInMonth;

        // Check leap year
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            daysInMonth = 29;
        } else {
            daysInMonth = 28;
        }

        // Check number of days in each month
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } 
        else if (month == 2) {
            // February already handled above
        } 
        else {
            daysInMonth = 31;
        }

        // Calculate next date
        if (day < daysInMonth) {
            day++;
        } 
        else {
            day = 1;

            if (month < 12) {
                month++;
            } 
            else {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d%n", day, month, year);

        sc.close();
    }
}
