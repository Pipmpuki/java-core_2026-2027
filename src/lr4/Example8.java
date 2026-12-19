package lr4;

import java.util.Scanner;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();

        System.out.println("Введите ключ");
        int shift = Integer.parseInt(in.nextLine().trim());

        String encrypted = Encrypt.getEncryptString(text, shift);
        System.out.println("Текст после преобразования: " + encrypted);

        while (true) {
            System.out.println("Выполнить обратное преобразование? (y/n)");
            String answer = in.nextLine().trim();

            if (answer.equalsIgnoreCase("y")) {
                String decrypted = Encrypt.getEncryptString(encrypted, -shift);
                System.out.println("Исходный текст: " + decrypted);
                break;
            } else if (answer.equalsIgnoreCase("n")) {
                System.out.println("До свидания!");
                break;
            } else {
                System.out.println("Введите корректный ответ");
            }
        }

        in.close();
    }

    public static class Encrypt {
        public static String getEncryptString(String encryptString, int shift) {
            char[] arrayChar = encryptString.toCharArray();
            long[] arrayInt = new long[arrayChar.length];
            char[] arrayCharNew = new char[arrayChar.length];

            for (int i = 0; i < arrayChar.length; i++) {
                arrayInt[i] = (long) arrayChar[i] + shift;
                arrayCharNew[i] = (char) arrayInt[i];
            }

            encryptString = new String(arrayCharNew);
            return encryptString;
        }
    }
}
