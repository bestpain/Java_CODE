package challenges_designs_patterns.solid.isp.q1.bad;

public class Demo {
    public static void main(String[] args) {
        Bike motorCycle= new MotorCycle("Honda",50);
        Bike bicycle = new Bicycle("Hercules",false, 20);

        motorCycle.turnOnEngine();
        motorCycle.accelerate();
        motorCycle.applyBrakes();
        motorCycle.turnOffEngine();

        bicycle.turnOnEngine(); // fails to implement Bike class
        bicycle.accelerate();
        bicycle.applyBrakes();
        bicycle.turnOffEngine();
    }
}
