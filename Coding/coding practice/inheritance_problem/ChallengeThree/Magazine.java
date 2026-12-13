package ChallengeThree;

import java.util.Arrays;

public class Magazine extends Item {
    private final String version;

    public Magazine(String title, int publishedYear, String versionNumber){
        super(title,publishedYear);
        this.version = versionNumber;
    }

    @Override
    public String toString() {
        return super.toString()+ "Version number of this Magazine is %s\n".formatted(version);
    }
}
