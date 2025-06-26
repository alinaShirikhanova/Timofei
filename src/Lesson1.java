//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Lesson1 {
    public static void main(String[] args) {

////        String a = consol.nextLine();
////        String x = a;
//        System.out.println(10.0 / 3);
//        System.out.println("Результат: " + (10 + 4));
////        int x, i;
////        int x = 10;
////        System.out.println(x);
        byte n = 127;

//        byte first = 127;
//        byte second = 127;
//        int result = first + second;
//
//        long number = 2147899900000000000L;
        Scanner consol = new Scanner(System.in);
//        byte first = consol.nextByte();
//        int second = consol.nextInt();
//
//        System.out.println(first);
//        System.out.println(second);
//        int number = consol.nextInt();
//        System.out.println(number % 10);
//        System.out.println(number / 10);

        // Пользователь вводит четырехзначное число.
//        Вывести все цифры числа
        int x = consol.nextInt();
        System.out.println(x / 1000);
        System.out.println(x / 100 % 10);
        System.out.println(x / 10 % 10);
        System.out.println(x % 10);
    }
}