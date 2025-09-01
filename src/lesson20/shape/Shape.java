package lesson20.shape;

public abstract class Shape {
    private String color;

    public Shape( String color) {
        this.color = color;
    }

    public abstract double getSquare();

    public void printInfo(){
        System.out.printf("Фигура цвета: %s", color);
    }
}

//Animal с методом makeSound() и наследников