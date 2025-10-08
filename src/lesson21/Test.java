package lesson21;


import lesson22.Map;

public class Test {
    public static void main(String[] args) {
//        Дженерики - обобщения
//        Box box = new Box<>(5);
//        box.setValue(90);
//
//        Box<String> box2 = new Box<>("90");
//
//        Matrix<Integer> matrix = new Matrix<>(new Integer[][]{{123, 23, 45}, {12, 34, 45}});
//
//        Box<String> box = new Box<>("ksfjk");
//
//        box.setValue("90");
//
//        String value = box.getValue();

//        Box2 box2 = new Box2(10);
//        box2.setValue(new User("Ivan123", "123"));
//        Integer value = (Integer) box2.getValue();
//        System.out.println(value + value);
        Box<Integer> box = new Box<>(10);
        Integer value = box.getValue();
//        box.setValue(new User("kdfjkjf", "dfjkfj"));

    }
}
