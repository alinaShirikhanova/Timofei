public class Lesson9 {
    public static void main(String[] args) {
//        int i = 5;
//        String line = "Hello";
//        boolean b = true;
//        print1();
//        System.out.println("djfdfhjsfhj");
//        print();
//        printNumber(1);
//        printNumber(1);
//        System.out.println(factorial(3));
        String line = "123";
//        System.out.println(max(line, 0, 0));

    }

//    public static int max(String x, int max, int index) {
//        if (index == x.length()) return max;
//        if (max < x.charAt(index))
//            max = x.charAt(index);
//        return max(x, max, index+ 1);
//    }



    private static int factorial(int n){
        if (n == 1) return 1;
        return n * factorial(n - 1);
    }

//    private static

    private static int fib(int n){
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);

    }


    private static void printNumber(int n) {
        if (n == 4) return;
        printNumber(n + 1);
        System.out.println(n);
    }

    // Базовый случай
//    private static void printNumber(int n) {
//        if (n <= 3) {
//            System.out.println(n);
//            printNumber(n + 1);
//        }
//    }

//    private static void printNumber2(int n) {
//        if (n == 3) return;
//        System.out.println(n);
//        printNumber2(n + 1);
//    }

    private static void print() {
        System.out.println("Morning");
        print();
    }

    public static void print1() {
        print2();
    }

    private static void print2() {
        print3();
    }

    private static void print3() {
        System.out.println("Hello");
    }


}
