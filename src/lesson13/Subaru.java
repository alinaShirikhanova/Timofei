package lesson13;

public class Subaru {
    String color;
    double price;
    int hp;

    // Конструктор

    public Subaru(String c, double p, int h){
        this.color = c;
        this.price = p;
        this.hp = h;
    }

    public void start(){
        System.out.printf("Машина цвета %s поехала%n", this.color);
    }
}
