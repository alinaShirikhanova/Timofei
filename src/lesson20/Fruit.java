package lesson20;

public abstract class Fruit {
    protected String name;

    public Fruit(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void printInfo(){
        System.out.printf("Фрукт: %s", name);
    }
}


class Apple extends Fruit {
    private String color;

    public Apple(String name, String color) {
        super(name);
        this.color = color;
    }
}

class PinaApple {

}

class Pear{

}