package ChallengeThree;

import java.util.Arrays;

public class DVD extends Item{
    private final double durationInMinutes;

    public DVD(String title, int publishedYear, double durationInMinutes) {
        super(title, publishedYear);
        this.durationInMinutes = durationInMinutes;
    }

    @Override
    public String toString() {
        return super.toString()+ "DVD duration is  %.2f\n".formatted(durationInMinutes);
    }
}
