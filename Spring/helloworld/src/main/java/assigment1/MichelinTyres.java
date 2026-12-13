package assigment1;

import org.springframework.stereotype.Component;

@Component("michelinTyres")
public class MichelinTyres implements Tyres{
    @Override
    public void rotate() {
        System.out.println("Michelin tyres rotating");
    }
}
