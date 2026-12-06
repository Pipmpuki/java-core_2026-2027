package timus;

import java.util.Scanner;

public class Timus2012 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int f = in.nextInt();

        if (60 + (12 - f) * 45 <= 300) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}