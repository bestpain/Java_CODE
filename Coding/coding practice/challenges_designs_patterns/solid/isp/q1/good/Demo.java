package challenges_designs_patterns.solid.isp.q1.good;

public class Demo {
    public static void main(String[] args) {
        MotorCycle motorCycle= new MotorCycle("Honda",50);
        Bike bicycle = new Bicycle("Hercules",false, 20);

        motorCycle.turnOnEngine();
        motorCycle.accelerate();
        motorCycle.applyBrakes();
        motorCycle.turnOffEngine();

        bicycle.accelerate();
        bicycle.applyBrakes();
    }
}
