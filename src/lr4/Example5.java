package lr4;

import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        int rows = 6, cols = 4;
        int[][] source = new int[rows][cols];
        Random random = new Random();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                source[r][c] = random.nextInt(90) + 10;
            }
        }

        int[][] transposed = new int[cols][rows];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                transposed[c][r] = source[r][c];
            }
        }

        print(source);
        System.out.println("Транспонированная матрица:");
        print(transposed);
    }

    private static void print(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
}
