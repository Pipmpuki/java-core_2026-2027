package lr4;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Высота треугольника: ");
        int height = in.nextInt();
        if (height <= 0) {
            System.out.println("Высота должна быть положительной");
            in.close();
            return;
        }
        for (int row = 1; row <= height; row++) {
            System.out.println("*".repeat(row));
        }
        in.close();
    }
}
