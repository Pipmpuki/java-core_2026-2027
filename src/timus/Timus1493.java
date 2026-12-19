package timus;

import java.util.Scanner;

public class Timus1493 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String ticket = in.next();
        in.close();
        int number = Integer.parseInt(ticket);
        boolean result = number > 0 && lucky(number - 1) || number < 999999 && lucky(number + 1);
        System.out.println(result ? "Yes" : "No");
    }

    private static boolean lucky(int number) {
        String value = String.format("%06d", number);
        int first = value.charAt(0) + value.charAt(1) + value.charAt(2);
        int last = value.charAt(3) + value.charAt(4) + value.charAt(5);
        return first == last;
    }
}
