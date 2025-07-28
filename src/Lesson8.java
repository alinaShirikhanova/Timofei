import java.util.Arrays;
import java.util.Scanner;

public class Lesson8 {
    public static void main(String[] args) {
        int x1 = 3;
        int x2 = 3;
        double x3 = 3;
        int x4 = 3;
//        System.out.println("x1 = " + x1, x2");
//        System.out.printf("x1 = %d, x2 = %d", x1, x2);
//        System.out.printf("x1 = %.2f, x2 = %d", x3, x2, x1,x3);
//        String format = String.format("x1 = %.2f, x2 = %d", x3, x2);

//        Реализовать метод, возвращаюший true, если имя корректное и false в противном () -> случае
//        String name = "Hello";
//        char[] charArray = name.toCharArray();

//        for (int i = 65; i < 300; i++) {
//            System.out.printf("%d -> %c%n", i, (char) i);
//        }
//        printMarks(1, 2, 3, 4, 5, 6);
//        printMarks(1, 2, 3);
//        1 2 3 4 5 6 7 8 9
        Scanner sc = new Scanner(System.in);
//        ctrl alt v
//        String[] numbers = sc.nextLine().split(" ");
//        System.out.println(Arrays.toString(numbers));
//        int sum = 0;
//        for (String number : numbers) {
//            sum = Integer.parseInt(number);
//        }


//        int[] arr = new int[numbers.length];


//        показать как считать массив без размеров

    }
//    isAdult - принимает возраст и возращает true, если человек взрослый и иначе false

//    static boolean isAdult(int age){
//        return age >= 18;
//    }

    //    varargs

    public static int[] deleteEvenNumbers(int[] array){
        int cnt = 0;
        for (int elem : array) {
            if (elem % 2 == 1){
                cnt++;
            }
        }

        int[] newArray = new int[cnt];
        int ind = 0;
        for (int elem : array) {
            if (elem % 2 == 1){
                newArray[ind++] = elem;
            }
        }
        return newArray;
    }
    public static void printMarks(int... marks) {
        System.out.println(marks.length);
        for (int mark : marks) {
            System.out.println(mark);
        }
    }


}
