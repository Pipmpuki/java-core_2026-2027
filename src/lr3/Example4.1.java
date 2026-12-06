package lr3;

import java.util.Scanner;

class Example4_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Количество чисел: ");
        int count = in.nextInt();
        in.close();
        if (count < 0) {
            System.out.println("Количество не может быть отрицательным");
            return;
        }
        long sum = 0;
        int number = 1;
        boolean first = true;
        while (number <= count) {
            if (number % 5 == 2 || number % 3 == 1) {
                if (!first) System.out.print(" + ");
                System.out.print(number);
                sum += number;
                first = false;
            }
            number++;
        }
        System.out.println(" = " + sum);
    }
}
