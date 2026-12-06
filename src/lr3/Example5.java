package lr3;

import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Размер массива: ");
        if (!in.hasNextInt()) {
            System.out.println("Размер должен быть целым числом");
            in.close();
            return;
        }
        int n = in.nextInt();
        if (n <= 0) {
            System.out.println("Размер должен быть положительным");
            in.close();
            return;
        }
        int[] values = new int[n];
        for (int i = 0; i < n; i++)
            values[i] = 2 + 5 * i;
        System.out.println(java.util.Arrays.toString(values));
        in.close();
    }
}