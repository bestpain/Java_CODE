package ChallengeOne;

public class Bike extends Vehicle{
    private final boolean hasGear;

    public Bike(String brand, int year,boolean gear){
        super(brand, year);
        hasGear = gear;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("This Bike has %s.\n",(hasGear ? "gear" : "no gear"));
    }
}
