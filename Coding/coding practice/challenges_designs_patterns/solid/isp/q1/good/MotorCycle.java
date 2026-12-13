package challenges_designs_patterns.solid.isp.q1.good;

public class MotorCycle extends Bike implements Engine {
    String company;
    boolean isEngineOn;
    int speed;

    public MotorCycle(String company, int speed) {
        this.company = company;
        this.speed = speed;
    }

    @Override
    public void turnOnEngine() {
        isEngineOn = true;
        System.out.println("Engine is ON!");
    }

    @Override
    public void turnOffEngine() {
        isEngineOn = false;
        System.out.println("Engine is OFF!");
    }

    @Override
    public void applyBrakes() {
        speed =speed-10;
        System.out.println("MotorCycle Speed: " + this.speed);
    }

    @Override
    public void accelerate() {
        this.speed = this.speed + 10; // increase the speed
        System.out.println("MotorCycle Speed: " + this.speed);
    }
}
