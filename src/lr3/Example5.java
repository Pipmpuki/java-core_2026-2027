package lr3;

import java.util.Scanner;
public class Example5 {
private static long sum(int n, int mode) {
        long total = 0;
        if (mode == 1) { int i = 1; while (i <= n) { if (i % 5 == 2 || i % 3 == 1) total += i; i++; } }
        else if (mode == 2) { int i = 1; if (n > 0) do { if (i % 5 == 2 || i % 3 == 1) total += i; i++; } while (i <= n); }
        else for (int i = 1; i <= n; i++) if (i % 5 == 2 || i % 3 == 1) total += i;
        return total;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); System.out.print("Количество натуральных чисел: "); int n = in.nextInt();
        if (n < 0) { System.out.println("Количество не может быть отрицательным"); in.close(); return; }
        for (int mode = 1; mode <= 3; mode++) System.out.println("Вариант " + mode + ", сумма: " + sum(n, mode));
        in.close();
    }
}
