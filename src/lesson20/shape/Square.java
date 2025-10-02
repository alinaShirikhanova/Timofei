package lesson20.shape;

public class Square extends Shape {
    private double width;

    public Square(String color, double width) {
        super( color);
        this.width = width;
    }


    @Override
    public double getSquare() {
        return 0;
    }

    public void printInfo(){
        super.printInfo();
        System.out.printf("Фигура цвета: %s", width, color);
    }
}