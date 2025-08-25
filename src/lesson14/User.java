package lesson14;

public class User {
    //   final String name;
//    String name;
    String login;
    String password;
    int age;
    static int counter;
    static User[] users = new User[3];

    static {

    }

    public User(String name, String login, String password, int age) {
//        this.name = name;
        this.login = login;
        this.password = password;
        this.age = age;
        users[counter++] = this;
    }

    public User(String login, String password) {
        this.login = login;
        this.password = password;
        users[counter++] = this;
    }

//    public static void printUsers() {
////        System.out.println(this.name);
//        for (User user : users) {
//            if (user != null) {
//                System.out.println(user.name);
//            }
//        }
//    }

//    public void printInfo() {
//        System.out.println(counter);
//        System.out.printf("%s %s %s", this.name, this.login, this.password);
//    }

//    public void test(final int NUM){
//
//    }
}
