package Polymorphism;

public class ElectricCar extends Car{
    private double avgKmPerCharge;
    private int batterySize;

    public ElectricCar(String desc, double average, int batterySize){
        super(desc);
        this.avgKmPerCharge = average;
        this.batterySize = batterySize;
    }
    public ElectricCar(String name){
        super(name);
    }
    public void charge(){
        System.out.println("Electric is charging");
    }
    @Override
    public void drive() {
        System.out.println("Electric Car is driving");
    }
}
