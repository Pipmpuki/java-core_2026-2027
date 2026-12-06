package lr3;

import java.util.Scanner;

class Example1_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите название дня недели: ");
        String day = in.nextLine().trim().toLowerCase();
        int number = switch (day) {
            case "понедельник" -> 1;
            case "вторник" -> 2;
            case "среда" -> 3;
            case "четверг" -> 4;
            case "пятница" -> 5;
            case "суббота" -> 6;
            case "воскресенье" -> 7;
            default -> 0;
        };
        if (number == 0) System.out.println("Такого дня нет");
        else System.out.println(number);
        in.close();
    }
}
