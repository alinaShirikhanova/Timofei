package lesson21;

public class Matrix<T> {
    private T[][] matrix;

    public Matrix(T[][] matrix) {
        this.matrix = matrix;
    }

    public int sum(){
        int sum = 0;
        for (Object[] ints : matrix) {
            for (Object anInt : ints) {
//                sum += anInt;
            }
        }
        return sum;
    }
}
