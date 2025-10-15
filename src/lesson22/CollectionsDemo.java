package lesson22;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CollectionsDemo {
    public static void main(String[] args) {
//        List<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(11);
//        list.add(12);
//        list.add(13);
//        list.add(14);

//        List<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(10);
//        list.add(10);
//        list.add(10);
//        list.add(10);

//        Integer i1 = 10;
//        Integer i2 = 20;
//
//        System.out.println(i1.compareTo(i2));
        User user1 = new User();
        User user2 = new User();
        minValue(user1, user2);
    }

    public static <T extends Comparable<T>> T minValue(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }
}

class User implements Comparable<User> {
    String name;
    int age;
    int height;

    @Override
    public int compareTo(User o) {
        return this.age - o.age;
    }
}
