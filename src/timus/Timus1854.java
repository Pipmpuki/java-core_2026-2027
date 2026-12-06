package timus;

import java.util.ArrayList;
import java.util.List;

public class Timus1854 {
    public static void main(String[] args) {
        java.util.Scanner in = new java.util.Scanner(System.in);
        long n = in.nextLong();
        in.close();

        int limit = 1_000_000;
        boolean[] composite = new boolean[limit + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 3; i <= limit; i += 2) {
            if (!composite[i]) {
                primes.add(i);
                if ((long) i * i <= limit) {
                    for (int j = i * i; j <= limit; j += 2 * i) composite[j] = true;
                }
            }
        }

        long squareRoot = 1;
        long remaining = n;
        for (int prime : primes) {
            if ((long) prime * prime > remaining) break;
            int exponent = 0;
            while (remaining % prime == 0) {
                remaining /= prime;
                exponent++;
            }
            for (int i = 0; i < exponent / 2; i++) squareRoot *= prime;
        }
        long leftoverRoot = (long) Math.sqrt(remaining);
        while ((leftoverRoot + 1) <= remaining / (leftoverRoot + 1)) leftoverRoot++;
        while (leftoverRoot > remaining / leftoverRoot) leftoverRoot--;
        if (leftoverRoot * leftoverRoot == remaining) squareRoot *= leftoverRoot;

        System.out.println(squareRoot * squareRoot);
    }
}
