package timus;

import java.util.Scanner;

public class Timus1567 {
    private static final String[] KEYS = {"abc", "def", "ghi", "jkl", "mno", "pqr", "stu", "vwx", "yz", ".,!"};
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String slogan = in.nextLine();
        in.close();
        int cost = 0;
        for (char symbol : slogan.toCharArray()) {
            if (symbol == ' ') {
                cost++;
                continue;
            }
            for (String key : KEYS) {
                int position = key.indexOf(symbol);
                if (position >= 0) {
                    cost += position + 1;
                    break;
                }
            }
        }
        System.out.println(cost);
    }
}
