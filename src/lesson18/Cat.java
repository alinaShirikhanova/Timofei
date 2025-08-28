package lesson18;

//class NewString extends String
public class Cat extends Animal {
    String breed;

    public Cat(int age, String breed) {
        super(age);
        this.breed = breed;
    }

    //    @Override
//    void sound(){
//        super.sound();
//        System.out.println("МЯУ");
//    }

    public void meow(){
        System.out.println("МЯУ");
    }
}