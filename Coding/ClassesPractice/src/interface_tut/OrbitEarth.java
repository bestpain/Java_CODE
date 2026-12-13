package interface_tut;

public interface OrbitEarth extends FlightEnabled{

    void achieveOrbit();

    static void log(String description){
        var today = new java.util.Date();
        System.out.println(today+": "+ description);
    }

    private static  void logState(FlightStages stage, String description){
        description = stage + ": " + description;
        log(description);
    }

    @Override
    default FlightStages transition(FlightStages stage) {
        FlightStages nextStage = FlightEnabled.super.transition(stage);
        logState(stage, " Beginning Transition to "+ nextStage);
        return nextStage;
    }
}
