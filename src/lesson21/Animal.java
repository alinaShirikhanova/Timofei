package lesson21;


public interface Animal {
    void eat();

   default void sleep(){
       System.out.println("Я сплю");
    }

   static void printInfo(){
        System.out.println("Я животное");
    }
}
