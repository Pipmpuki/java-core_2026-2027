package lr4;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Высота: ");
        int height = in.nextInt();
        if (height <= 0) {
            System.out.println("Высота должна быть положительной");
            in.close();
            return;
        }
        char[][] array = new char[height][];

        for (int i = 0; i < height; i++) {
            array[i] = new char[i + 1];

            for (int j = 0; j <= i; j++) {
                array[i][j] = '*';
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
        in.close();
    }
}
