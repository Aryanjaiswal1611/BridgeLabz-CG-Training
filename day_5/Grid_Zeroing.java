public class Grid_Zeroing {
    public static void main(String[] args) {

        int[][] grid = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        boolean[] zeroRows = new boolean[3];
        boolean[] zeroCols = new boolean[3];

        // First Pass: Record original zero positions
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == 0) {
                    zeroRows[i] = true;
                    zeroCols[j] = true;
                }
            }
        }

        // Second Pass: Set corresponding rows and columns to zero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (zeroRows[i] || zeroCols[j]) {
                    grid[i][j] = 0;
                }
            }
        }

        // Print updated grid
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}