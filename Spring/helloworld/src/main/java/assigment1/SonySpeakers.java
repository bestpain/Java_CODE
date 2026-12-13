package assigment1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("sonySpeakers")
@Primary
public class SonySpeakers implements Speakers{
    @Override
    public void makeSound() {
        System.out.println("Sony speakers playing");
    }
}
