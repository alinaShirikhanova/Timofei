package lesson21;

public class Cat implements Animal{
    @Override
    public void eat() {
        System.out.println("Кот ест");
    }

    @Override
    public void sleep() {
        System.out.println("Я сплю по-другому");
    }
}
