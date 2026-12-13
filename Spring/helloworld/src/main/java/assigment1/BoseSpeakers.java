package assigment1;

import org.springframework.stereotype.Component;

@Component("boseSpeakers")
public class BoseSpeakers implements Speakers{
    @Override
    public void makeSound() {
        System.out.println("Sony speakers playing");
    }
}
