package lr3;

import java.util.Scanner;
public class Example4 {
public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        int a = in.nextInt(), b = in.nextInt();
        int low = Math.min(a, b), high = Math.max(a, b);
        System.out.print("while: "); int x = low; while (x <= high) System.out.print((x++) + " ");
        System.out.print("\ndo-while: "); x = low; do { System.out.print((x++) + " "); } while (x <= high);
        System.out.print("\nfor: "); for (x = low; x <= high; x++) System.out.print(x + " ");
        System.out.println(); in.close();
    }
}
