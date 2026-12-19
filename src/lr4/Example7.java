package lr4;

import java.util.Scanner;

public class Example7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Строки и столбцы: ");
        int rows = in.nextInt(), cols = in.nextInt();
        if (rows <= 0 || cols <= 0) {
            System.out.println("Размеры должны быть положительными");
            in.close();
            return;
        }
        int[][] a = new int[rows][cols];
        int value = 1;
        for (int r = 0; r < rows; r++) {
            if (r % 2 == 0) {
                for (int c = 0; c < cols; c++) {
                    a[r][c] = value++;
                }
            } else {
                for (int c = cols - 1; c >= 0; c--) {
                    a[r][c] = value++;
                }
            }
        }
        for (int[] row : a) {
            System.out.println(java.util.Arrays.toString(row));
        }
        in.close();
    }
}
