package challenges_datamanpulations.phase2;

import java.util.Collection;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        User john = new User(1, "john" , 28 , new Address("Delhi", "Delhi", 110001));
        System.out.println(updateCity(john, "pune"));
        System.out.println(john);
    }

    public static User updateCity(User user, String newCity) {

        Address newAddress = user.getAddress()
                .withCity(newCity);

        return user.withAddress(newAddress);
    }

}
