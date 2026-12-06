package lr3;

public class Example6 {
    public static void main(String[] args) {
        int size = 10;
        char[] letters = new char[size];
        for (int i = 0; i < letters.length; i++)
            letters[i] = (char) ('a' + 2 * i);
        System.out.println("Прямой порядок: " + new String(letters));
        System.out.print("Обратный порядок: ");
        for (int i = letters.length - 1; i >= 0; i--)
            System.out.print(letters[i]);
        System.out.println();
    }
}