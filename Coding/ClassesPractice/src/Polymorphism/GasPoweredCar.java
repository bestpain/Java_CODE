package Polymorphism;

public class GasPoweredCar extends Car{
    private double avgKmPerLiter;
    private int cylinders;

    @Override
    protected void runEngine() {
        System.out.printf("Gas -> %s is running which is gas engine\n", getDescription());
    }

    public GasPoweredCar(String name){
        super(name);
    }
    public GasPoweredCar(String desc, double average, int cylinders){
        super(desc);
        this.avgKmPerLiter = average;
        this.cylinders = cylinders;
    }
    @Override
    public void drive() {
        super.drive();
        System.out.println("Gas -> GasPoweredCar is driving");
    }
}
