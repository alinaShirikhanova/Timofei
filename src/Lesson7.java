import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Lesson7 {
    public static void main(String[] args) {
//        String line = "Hello";
//        StringBuilder reversed = new StringBuilder();
//        for (int i = line.length() - 1; i >= 0; i--) {
//            reversed.append(line.charAt(i));
//        }
//        Методы
//        printHello();
//        printHello();
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
//        printCard("Антон");
//        Параметры - переменные, в которые мы передаем значения
//        Аргумент - значение, которое присваивается в параметр
//        int[] array = {1, 2, 3, 4, 5};
//        setValue(array, 2, 900);
//        System.out.println(Arrays.toString(array));
//        String n = "Тимофей";
//        printCard(n);
//        int number = 5;
//        printNumber(number);
//        printVisitCard(1, "jfdsfkjd");
        int a = 1;
        int b = 2;
        int c = 3;
        int res1 = max(a, b);
        int res = max(res1, c);
    }

    public static int max(int a, int b) {
        int maxi = a > b ? a : b;
        return maxi;
    }

//    public static void printVisitCard(String name, String phoneNumber){
//        System.out.println("**************************");
//        System.out.println("Имя: " + name);
//        System.out.println("Номер телефона: " + phoneNumber);
//        System.out.println("**************************");
//    }
//
//    public static void printVisitCard(int age, String phoneNumber){
//        System.out.println("**************************");
//        System.out.println("Имя: " + name);
//        System.out.println("Номер телефона: " + phoneNumber);
//        System.out.println("**************************");
//    }
//    public static void printVisitCard(String phoneNumber, int age) {
//        System.out.println("**************************");
//        System.out.println("Имя: " + name);
//        System.out.println("Номер телефона: " + phoneNumber);
//        System.out.println("**************************");
//    }
//

//    public static void printNumber(int num) {
//        System.out.println(num);
//    }

    public static void printCard(String name) {
        String lowerCase = name.toLowerCase();
        System.out.println("С днем рождения, " + name);
    }

    public static void setValue(int[] array, int index, int value) {
        array[index] = value;
    }

    private static void printHello() {
        System.out.println("Hello");
    }

}
