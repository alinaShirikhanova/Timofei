package lesson21;

public class Test {
    public static void main(String[] args) {
//        Дженерики - обобщения
//        Box box = new Box<>(5);
//        box.setValue(90);
//
//        Box<String> box2 = new Box<>("90");

        Matrix<Integer> matrix = new Matrix<>(new Integer[][]{{123, 23, 45}, {12, 34, 45}});

        Box<String> box = new Box<>("ksfjk");

        box.setValue("90");

        String value = box.getValue();
    }
}
