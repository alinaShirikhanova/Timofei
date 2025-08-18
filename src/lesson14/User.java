package lesson14;

public class User {
    String name;
    String login;
    String password;
    int age;
    static int counter = 0;


    public User(String name, String login, String password, int age){
        this.name = name;
        this.login = login;
        this.password = password;
        this.age = age;
        counter++;
    }

    public User(String login, String password){
        this.login = login;
        this.password = password;
        counter++;
    }
}
