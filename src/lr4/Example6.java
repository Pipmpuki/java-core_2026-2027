package lr4;

import java.util.Random;

public class Example6 {
    public static void main(String[] args) {
        int rows = 4, cols = 5;
        int[][] source = new int[rows][cols];
        Random random = new Random();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                source[r][c] = random.nextInt(90) + 10;
            }
        }

        int removeRow = random.nextInt(rows), removeCol = random.nextInt(cols);
        int[][] result = new int[rows - 1][cols - 1];

        for (int r = 0, rr = 0; r < rows; r++) {
            if (r != removeRow) {
                for (int c = 0, cc = 0; c < cols; c++) {
                    if (c != removeCol) {
                        result[rr][cc++] = source[r][c];
                    }
                }
                rr++;
            }
        }

        System.out.println("Удалены строка " + removeRow + " и столбец " + removeCol);
        print(source);
        System.out.println("Результат:");
        print(result);
    }

    private static void print(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
}
