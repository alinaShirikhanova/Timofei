package lesson17;

public class Car {
    protected String model;
    int hp;

    public Car(String model, int hp) {
        this.model = model;
        this.hp = hp;
    }

//    public Car() {
//    }

    void start(){
        System.out.println("Машина поехала");
    }


    void stop(){
        System.out.println("Машина остановилась");
    }

    public String toString(){
        return model + " " + hp;
    }


}

