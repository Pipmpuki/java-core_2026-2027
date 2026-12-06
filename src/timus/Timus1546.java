package timus;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Timus1546 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line);
        }
        lines.sort(Timus1546::compareJapanese);
        for (String value : lines) {
            System.out.println(value);
        }
    }

    private static int compareJapanese(String first, String second) {
        int i = 0;
        int j = 0;
        while (i < first.length() && j < second.length()) {
            char a = first.charAt(i);
            char b = second.charAt(j);
            boolean digitA = Character.isDigit(a);
            boolean digitB = Character.isDigit(b);
            if (digitA && digitB) {
                int endA = i;
                int endB = j;
                while (endA < first.length() && Character.isDigit(first.charAt(endA))) endA++;
                while (endB < second.length() && Character.isDigit(second.charAt(endB))) endB++;
                int significantA = i;
                int significantB = j;
                while (significantA < endA - 1 && first.charAt(significantA) == '0') significantA++;
                while (significantB < endB - 1 && second.charAt(significantB) == '0') significantB++;
                int lengthA = endA - significantA;
                int lengthB = endB - significantB;
                if (lengthA != lengthB) return Integer.compare(lengthA, lengthB);
                for (int k = 0; k < lengthA; k++) {
                    int digitOrder = Character.compare(first.charAt(significantA + k), second.charAt(significantB + k));
                    if (digitOrder != 0) return digitOrder;
                }
                int zerosA = significantA - i;
                int zerosB = significantB - j;
                if (zerosA != zerosB) return Integer.compare(zerosB, zerosA);
                i = endA;
                j = endB;
            } else if (digitA != digitB) {
                return digitA ? -1 : 1;
            } else {
                int order = Character.compare(a, b);
                if (order != 0) return order;
                i++;
                j++;
            }
        }
        return Integer.compare(first.length() - i, second.length() - j);
    }
}
