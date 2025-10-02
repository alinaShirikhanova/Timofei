package lesson21;

public interface MathUtils {
    int PI = 10;
    double E = 2.122;


    default int sum(int a, int b){
        return calc(a, b);
    }

    default int sum(int a, int b, int c){
        return calc(a, b);
    }

    private int calc(int ... numbers){
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}
