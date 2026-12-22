
public class Saddle_Point {
    public static void main(String[] args) {

        int[][] arr = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        for (int i = 0; i < 3; i++) {

            int min = arr[i][0];
            int col = 0;

            // Find minimum in row
            for (int j = 1; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            // Check maximum in column
            boolean flag = true;

            for (int k = 0; k < 3; k++) {
                if (arr[k][col] > min) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                System.out.println("Saddle Point: " + min +
                    " at (Row " + (i + 1) +
                    ", Col " + (col + 1) + ")");
                return;
            }
        }

        System.out.println("No Saddle Point Found");
    }
}
