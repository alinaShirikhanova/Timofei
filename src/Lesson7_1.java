import java.util.Scanner;

public class Lesson7_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        fillArray(array);
        array = deleteEvenNumbers(array);
    }

    private static void upper25(int[] array){
        for (int i = 0; i < array.length; i++) {
            array[i] *= 25;
        }
    }

    private static void fillArray(int[] array) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
    }

    private static int[] deleteEvenNumbers(int[] array) {
        int cnt = 0;
        for (int elem : array) {
            if (elem % 2 == 1) {
                cnt++;
            }
        }

        int[] newArray = new int[cnt];
        int ind = 0;
        for (int elem : array) {
            if (elem % 2 == 1) {
                newArray[ind++] = elem;
            }
        }
        return newArray;
    }


}

