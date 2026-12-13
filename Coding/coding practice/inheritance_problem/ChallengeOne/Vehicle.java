package ChallengeOne;

abstract public class Vehicle {
    private final String brandName;
    private final int year;

    public Vehicle(String brand, int mfgYear){
        brandName = brand;
        year = mfgYear;
    }

    public void displayInfo() {
        System.out.printf("The vehicle brand is %s and manufacture year is %d\n",brandName, year);
    }
}
