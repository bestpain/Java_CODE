package Polymorphism;

public class HybridCar extends Car{
    private double avgKmPerLitre;
    private int batterySize;
    private int cylinders;

    public HybridCar(String desc, double average, int batterySize, int cylinders){
        super(desc);
        this.avgKmPerLitre = average;
        this.batterySize = batterySize;
        this.cylinders = cylinders;
    }
    public HybridCar(String name){
        super(name);
    }
    @Override
    public void drive() {
        super.drive();
        System.out.println("HybridCar is driving");
    }
}
