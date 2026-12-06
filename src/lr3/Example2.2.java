package lr3;

import java.math.BigInteger;
import java.util.Scanner;

class Example2_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Количество чисел Фибоначчи: ");
        int count = in.nextInt();
        in.close();
        if (count < 0) {
            System.out.println("Количество не может быть отрицательным");
            return;
        }
        BigInteger first = BigInteger.ONE;
        BigInteger second = BigInteger.ONE;
        for (int index = 0; index < count; index++) {
            if (index > 0) System.out.print(" ");
            System.out.print(first);
            BigInteger next = first.add(second);
            first = second;
            second = next;
        }
        System.out.println();
    }
}
