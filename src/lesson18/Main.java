package lesson18;

public class Main {
    public static void main(String[] args) {
//        Cat cat = new Cat(12, "Чеширский");
//        Animal animal = new Cat(12, "Чеширский");
//        Animal animal2 = new Dog(12, 10);
//        Cat cat = (Cat) animal;
//        animal.
//        cat.
//        System.out.println(((Cat) animal).breed);
//        System.out.println(((Dog) animal).earLength);
//        System.out.println(animal instanceof Cat);
//        instanceof

//        if (animal instanceof Cat cat){
//            cat.meow();
//        }


//        animal.
//        long b = 1;
//        int s = (int) b;
//        printInfo(new Dog(12, 10));


        User user = new User("1", "1");
//        System.out.println(user.login);
        System.out.println(user.getLogin());
//        user.login = ""
        user.setLogin("1");

    }
    public static void printInfo(Animal animal){
        System.out.println(((Cat) animal).breed);
//        Cat cat = (Cat) animal;
//        System.out.println(cat.breed);

    }
}
