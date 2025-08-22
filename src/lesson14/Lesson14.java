package lesson14;

import lesson15.MathUtils;

import java.util.Arrays;

public class Lesson14 {
    public static void main(String[] args) {
        User user1 = new User("Alina", "alina123", "123", 100);
        User user2 = new User("alina123", "123");
        User user3 = new User("Alina1", "alina1231", "1213", 100);
//        System.out.println(User.counter);
//        System.out.println(User.users);
//        User.printUsers();
//        user1.printInfo();
//        System.out.println(user1.counter);

//        final double PI;
//        System.out.println(PI);
//        PI = 13;
//        PI = 12;

        final int[] numbers = {1, 2, 3, 4};
//        numbers = {5, 6, 7, 8};
        numbers[0] = 100;
        numbers[1] = 100;
        numbers[2] = 100;
        System.out.println(Arrays.toString(numbers));

        final User user = new User("Alina", "alina123", "123", 100);
        user.age = 190;

//        Math.pow()

    }
}
