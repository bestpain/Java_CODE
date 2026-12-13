package ChallengeOne;

public class Car extends Vehicle{

    private final int doors;

    public Car(String brand, int mfgYear, int noOfDoors) {
        super(brand, mfgYear);
        doors = noOfDoors;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("No of doors in Car are %d.\n",(doors));
    }
}
