package lesson16;

public class Size {
    int ml;
    public static final Size SMALL = new Size(200);
    public static final Size MEDIUM = new Size(300);
    public static final Size BIG = new Size(500);

    private Size(int ml) {
        this.ml = ml;
    }
}
