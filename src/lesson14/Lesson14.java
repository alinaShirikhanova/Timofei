package lesson14;

public class Lesson14 {
    public static void main(String[] args) {
        User user1 = new User("Alina", "alina123", "123", 100);
        User user2 = new User("alina123", "123");
        User user3 = new User("Alina1", "alina1231", "1213", 100);
        System.out.println(User.counter);
//        System.out.println(user1.counter);
    }
}
