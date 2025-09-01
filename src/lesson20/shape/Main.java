package lesson20.shape;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] =  new Square( "white", 2);
        shapes[1] =  new Triangle( "black", 2, 2,3);
        shapes[2] =  new Square( "white", 2);

        for (Shape shape : shapes) {
            System.out.println(shape.getSquare());
        }
    }
}
