package challenges_SOLID.singleResponsibility.invalid;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Chef c1 = new Chef();
        c1.takeOrder(List.of(new Food(1,"Chicken burger"), new Food(2, "Coffee")));
        c1.cookFood();
        c1.serveFood();
    }
}
