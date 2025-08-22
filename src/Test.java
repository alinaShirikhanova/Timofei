//import java.util.Scanner;
//
//public class Test {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
////        int a = scanner.nextInt();
////        int b = scanner.nextInt();
////        double sum_pow = Math.pow(a, 2) + Math.pow(b, 2); //Я посмотрел методы класса Math,но так и не понял мочему у меня не сработал метод Math.pow().
////        System.out.println(Math.sqrt(sum_pow));
//        int v = scanner.nextInt();
//        int t = scanner.nextInt();
//        System.out.println((109 + v * t) % 109);
//    }
//}
//
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int all_min = scanner.nextInt();
        int hour = all_min / 60;
        int min = all_min % 60;
        System.out.println(hour % 24 + " " + min);

        int a = 10;
        int b = 12;
        int temp = a;
        a = b;
        b = temp;

        Lesson1 lesson1 = new Lesson1();
    }
}