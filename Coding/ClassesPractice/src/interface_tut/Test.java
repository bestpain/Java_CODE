package interface_tut;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] str){
        Bird bird = new Bird();
        Animal animal = bird;
        FlightEnabled flight = bird;
        Trackable track = bird;

        bird.eat();
        bird.move();
        inFlight(bird);
        inFlight(new Jet());

        Trackable truck = new Truck();
        truck.track();

       double kmsTravelled = 100;
       double milesTravelled = kmsTravelled* FlightEnabled.MILES_TO_KM;
        System.out.printf("The truck travelled %.2f km or %.2f miles%n", kmsTravelled ,milesTravelled);

        ArrayList<FlightEnabled> fliers = new ArrayList<>();
        fliers.add(bird);

        List<FlightEnabled> betterFliers = new ArrayList<>();
        betterFliers.add(bird);
        triggerFliers(betterFliers);
        flyFliers(betterFliers);
        landFliers(betterFliers);

        System.out.println("---".repeat(30));
        FlightEnabled jet1 = new Jet();
        jet1.transition(FlightStages.LAUNCH);
        FlightStages fs1 = FlightStages.GROUNDED;

        System.out.println("---".repeat(30));
        OrbitEarth.log("Testing");
        orbit(new Satellite());

    }

    private static void triggerFliers(List<FlightEnabled> fliersList){
        for(var flier : fliersList){
            flier.takeOff();
        }
    }

    private static void flyFliers(List<FlightEnabled> fliersList){
        for(var flier : fliersList){
            flier.fly();
        }
    }

    private static void landFliers(List<FlightEnabled> fliersList){
        for(var flier : fliersList){
            flier.land();
        }
    }

    private static void inFlight(FlightEnabled flier){
        flier.takeOff();
        flier.fly();
        if(flier instanceof Trackable tracker) tracker.track();
        flier.land();
    }

    private static void orbit(OrbitEarth flier){
        flier.takeOff();
        flier.fly();
        flier.land();
    }
}
