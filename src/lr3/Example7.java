package lr3;

public class Example7 {
    public static void main(String[] args) {
        char[] letters = new char[10];
        int index = 0;
        for (char c = 'A'; index < letters.length; c++) {
            if (c != 'A' && c != 'E' && c != 'I') letters[index++] = c;
        }
        System.out.println(java.util.Arrays.toString(letters));
    }
}
