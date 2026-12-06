package lr3;

import java.util.Random;

public class Example8 {
    public static void main(String[] args) {
        int[] values = new Random().ints(15, -20, 21).toArray();
        int min = values[0];
        for (int value : values) min = Math.min(min, value);
        System.out.println("Массив: " + java.util.Arrays.toString(values));
        System.out.println("Минимум: " + min);
        System.out.print("Индексы: ");
        for (int i = 0; i < values.length; i++)
            if (values[i] == min) System.out.print(i + " ");
        System.out.println();
    }
}
