package lesson18;

//class NewString extends String
public class Cat extends Animal {
    String breed;

    public Cat(int age, String breed) {
        super(age);
        this.breed = breed;
    }

    @Override
    void sound(){
        System.out.println("МЯУ");
    }

    static void doSmth(){
        System.out.println("Что-то CAT");
    }

    public void meow(){
        System.out.println("МЯУ");
    }
}