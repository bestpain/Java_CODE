package assigment1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("bridgeStoneTyres")
@Primary
public class BridgeStoneTyres implements Tyres{
    @Override
    public void rotate() {
        System.out.println("BridgeStone tyres rotating");
    }
}
