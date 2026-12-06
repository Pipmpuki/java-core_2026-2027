package lr3;

import java.util.Random;
import java.util.Arrays;

public class Example9 {
    public static void main(String[] args) {
        int[] values = new Random().ints(12, -50, 51).toArray();
        System.out.println("До сортировки: " + Arrays.toString(values));
        Arrays.sort(values);
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int temp = values[left];
            values[left] = values[right];
            values[right] = temp;
        }
        System.out.println("в порядке убыванию: " + Arrays.toString(values));
    }
}
