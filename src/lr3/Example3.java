package lr3;

import java.util.Scanner;
public class Example3 {
private static long[] fibonacci(int n, int mode) {
        long[] values = new long[n];
        if (n == 0) return values;
        values[0] = 1;
        if (n > 1) values[1] = 1;
        int i = 2;
        if (mode == 1) { while (i < n) { values[i] = values[i - 1] + values[i - 2]; i++; } }
        else if (mode == 2) { do { if (i < n) values[i] = values[i - 1] + values[i - 2]; i++; } while (i < n); }
        else { for (; i < n; i++) values[i] = values[i - 1] + values[i - 2]; }
        return values;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Количество чисел (0–90): ");
        int n = in.nextInt();
        if (n < 0 || n > 90) { System.out.println("Введите число от 0 до 90"); in.close(); return; }
        for (int mode = 1; mode <= 3; mode++) System.out.println("Вариант " + mode + ": " + java.util.Arrays.toString(fibonacci(n, mode)));
        in.close();
    }
}
