package lesson21;

public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Cat();
        Animal animal2 = new Flamingo();

        Animal[] animals = {animal1, animal2};

        for (Animal animal : animals) {
            animal.sleep();
        }

        Animal.printInfo();
    }
}
