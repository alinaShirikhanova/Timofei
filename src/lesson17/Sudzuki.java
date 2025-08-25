package lesson17;

public class Sudzuki extends Car {
    int defaultTemp;

    public Sudzuki(String model, int hp, int defaultTemp) {
        super(model, hp);
        this.defaultTemp = defaultTemp;
    }

    @Override
    void start(){
        System.out.println("Машина быстро поехала");
        System.out.println(model);
    }
}
