package lr3;

import java.util.Scanner;

class Example3_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        int first = in.nextInt();
        int second = in.nextInt();
        in.close();
        int low = Math.min(first, second);
        int high = Math.max(first, second);
        int value = low;
        while (true) {
            System.out.print(value);
            if (value == high) break;
            System.out.print(" ");
            value++;
        }
        System.out.println();
    }
}
