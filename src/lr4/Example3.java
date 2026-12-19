package lr4;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Строки и столбцы: ");
        int rows = in.nextInt(), cols = in.nextInt();
        if (rows <= 0 || cols <= 0) {
            System.out.println("Размеры должны быть положительными");
            in.close();
            return;
        }
        int[][] values = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            java.util.Arrays.fill(values[r], 2);
            System.out.println(java.util.Arrays.toString(values[r]));
        }
        in.close();
    }
}
