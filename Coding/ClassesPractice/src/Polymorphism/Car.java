package Polymorphism;

public class Car {
    private String description;

    public Car(String description) {
        this.description = description;
    }

    public void startEngine() {
        runEngine();
        System.out.println("Car-> from Car class.");
    }

    public void drive() {
        runEngine();
    }

    protected void runEngine() {
        String carType = getClass().getSimpleName();
        System.out.printf(" Car-> Car with name %s and type %s is running\n", description, carType);
    }

    public String getDescription() {
        return description;
    }

    public static Car generateCarType(String type, String desc){
        return switch (type.toUpperCase().charAt(0)){
            case 'G' -> new GasPoweredCar(desc);
            case 'E' -> new ElectricCar(desc);
            case 'H' -> new HybridCar(desc);
            default -> new Car("Unknown Car");
        };
    }
}
