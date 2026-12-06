package lr3;

import java.util.Scanner;

class Example1_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите название дня недели: ");
        String day = in.nextLine().trim().toLowerCase();
        int number;
        if (day.equals("понедельник")) number = 1;
        else if (day.equals("вторник")) number = 2;
        else if (day.equals("среда")) number = 3;
        else if (day.equals("четверг")) number = 4;
        else if (day.equals("пятница")) number = 5;
        else if (day.equals("суббота")) number = 6;
        else if (day.equals("воскресенье")) number = 7;
        else number = 0;
        if (number == 0) System.out.println("Такого дня нет");
        else System.out.println(number);
        in.close();
    }
}
