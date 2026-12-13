package challenges_concurrency.q1;

import java.util.Random;

class Shoes {
    Random random = new Random();
    private int id;

    public Shoes() {
        id = random.nextInt(1, 99);
    }
}

public class ShoesWarehouse {
    private final Shoes[] shoes;

    public ShoesWarehouse() {
        shoes = new Shoes[5];
    }

    public Shoes[] getShoes() {
        return shoes;
    }
}
