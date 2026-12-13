package interface_tut;

public class Satellite implements OrbitEarth{

    FlightStages stage = FlightStages.GROUNDED;
    @Override
    public void achieveOrbit() {
        transition("Orbit Achieved.");
    }

    @Override
    public void takeOff() {
        transition("Taking Off");
    }

    @Override
    public void land() {
        transition("landing");
    }

    @Override
    public void fly() {
        achieveOrbit();
        transition("Data collection while orbiting");
    }

   public void transition(String description){
       System.out.println(description);
       stage = transition(stage);
       stage.track();
   }

}
