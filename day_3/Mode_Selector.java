import java.util.Scanner;

public class Mode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: season as 'S' or 'W', followed by room temperature in Celsius
        String seasonInput = sc.next().trim().toUpperCase();
        char season = seasonInput.charAt(0);
        double temp = sc.nextDouble();

        String seasonName;
        String mode;
        int recommendedTarget;

        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
                recommendedTarget = 24;
            } else if (temp >= 23) {
                mode = "Eco Cool";
                recommendedTarget = 24;
            } else {
                mode = "Fan Only";
                recommendedTarget = 23;
            }
        } else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
                recommendedTarget = 22;
            } else if (temp <= 22) {
                mode = "Eco Heat";
                recommendedTarget = 21;
            } else {
                mode = "Fan Only";
                recommendedTarget = 22;
            }
        } else {
            System.out.println("Invalid Season: " + seasonInput);
            sc.close();
            return;
        }

        // Display active mode and recommended target temperature
        String tempDisplay;
        if (temp == (long) temp) {
            tempDisplay = String.valueOf((long) temp);
        } else {
            tempDisplay = String.valueOf(temp);
        }

        System.out.println("Season: " + seasonName + " | Temp: " + tempDisplay + " C -> Mode: " + mode
                + " | Recommended Target: " + recommendedTarget + " C");

        sc.close();
    }
}
