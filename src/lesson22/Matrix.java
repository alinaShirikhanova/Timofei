package lesson22;

public class Matrix<T extends Number> {
    private T[][] matrix;

    public Matrix(T[][] matrix) {
        this.matrix = matrix;
    }

    public double sum(){
        double sum = 0;
        for (T[] ints : matrix) {
            for (T anInt : ints) {
                sum += anInt.doubleValue();
            }
        }
        return sum;
    }
}
