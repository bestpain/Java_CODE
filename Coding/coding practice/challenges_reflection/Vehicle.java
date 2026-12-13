package challenges_reflection;

public class Vehicle {
    public String color;
    public int speed;
    private String registration;

    public void drive() {
        System.out.println("Vehicle Started.");
    }

    public String getSpeed(int val) {
        speed = val;
        return "Current speed is %d " + val;
    }

    private void stop() {
        System.out.println("Vehicle stopped.");
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "color='" + color + '\'' +
                ", registration='" + registration + '\'' +
                '}';
    }
}
