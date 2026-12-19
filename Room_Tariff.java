public class Room_Tariff {
    public static void main(String[] args) {
        char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double baseRate;
        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                return;
        }

        double nightlyRate = baseRate;
        if (peakSeason) {
            nightlyRate = nightlyRate * 1.25;
        }
        if (weekend) {
            nightlyRate += 500;
        }
        if (breakfast) {
            nightlyRate += 350;
        }

        double total = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
