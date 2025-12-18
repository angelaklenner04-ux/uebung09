package p2;

import java.util.Arrays;

public class P2_main {

    public static int[][] grid = new int[][] {
            {0, -1, 0},
            {-1, 0, -1},
            {0, 0, 0}
    };

    public static void main(String[] args) {

        // Grid zu Beginn
        printGrid();

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 0) {
                    grid[row][col] = countNeighbors(row, col);
                }
            }
        }

        // Grid nachdem die Nachbarn gezählt wurden
        System.out.println("===============");
        printGrid();
    }

    public static int countNeighbors(int row, int column) {
        int count = 0;

        // In einem 3x3 Grid um die übergebene Zelle (row, column) suchen
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = column - 1; j <= column + 1; j++) {

                // Checken, dass man nicht außerhalb des Grids sucht
                if (i >= 0 && i < 3 && j >= 0 && j < 3) {

                    // Anzahl der Nachbarn mit Wert -1 zählen
                    if (grid[i][j] == -1) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public static void printGrid() {
        for (int[] ints : grid) {
            System.out.println(Arrays.toString(ints));
        }
    }
}