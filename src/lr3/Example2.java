package lr3;

import java.util.Scanner;
public class Example2 {
private static final String[] DAYS = {"понедельник", "вторник", "среда", "четверг", "пятница", "суббота", "воскресенье"};
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите день недели: ");
        String day = in.nextLine().trim().toLowerCase();
        int numberIf = findWithIf(day, 0);
        int numberSwitch = switch (day) {
            case "понедельник" -> 1; case "вторник" -> 2; case "среда" -> 3;
            case "четверг" -> 4; case "пятница" -> 5; case "суббота" -> 6; case "воскресенье" -> 7;
            default -> 0;
        };
        System.out.println("Вложенные условия: " + (numberIf == 0 ? "такого дня нет" : numberIf));
        System.out.println("switch: " + (numberSwitch == 0 ? "такого дня нет" : numberSwitch));
        in.close();
    }
    private static int findWithIf(String day, int index) {
        if (index == DAYS.length) return 0;
        if (DAYS[index].equals(day)) return index + 1;
        return findWithIf(day, index + 1);
    }
}
