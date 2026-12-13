package assigment1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class VehicleService{

    private Tyres tyre;
    private Speakers speaker;

    @Autowired
    public VehicleService(Tyres tyre, @Qualifier("boseSpeakers") Speakers speaker){
        this.tyre = tyre;
        this.speaker =speaker;
    }

    public void startVehicle() {
        tyre.rotate();
    }

    public void playMusic() {
        speaker.makeSound();
    }

    public Tyres getTyre() {
        return tyre;
    }

    public Speakers getSpeaker() {
        return speaker;
    }
}
