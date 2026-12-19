package lr4;

import java.util.Scanner;

public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();

        System.out.println("Введите ключ");
        long shift = Integer.parseInt(in.nextLine().trim());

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
        private static final String[] ALPHABETS = {
                "абвгдеёжзийклмнопрстуфхцчшщъыьэюя",
                "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ",
                "abcdefghijklmnopqrstuvwxyz",
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
        };

        public static String getEncryptString(String encryptString, long shift) {
            char[] arrayChar = encryptString.toCharArray();
            long[] arrayInt = new long[arrayChar.length];
            char[] arrayCharNew = new char[arrayChar.length];

            for (int i = 0; i < arrayChar.length; i++) {
                arrayCharNew[i] = arrayChar[i];

                for (String alphabet : ALPHABETS) {
                    int index = alphabet.indexOf(arrayChar[i]);
                    if (index >= 0) {
                        arrayInt[i] = index + shift;
                        int position = Math.floorMod(arrayInt[i], alphabet.length());
                        arrayCharNew[i] = alphabet.charAt(position);
                        break;
                    }
                }
            }

            encryptString = new String(arrayCharNew);
            return encryptString;
        }
    }
}
