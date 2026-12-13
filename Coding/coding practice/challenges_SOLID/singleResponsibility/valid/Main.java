package challenges_SOLID.singleResponsibility.valid;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Restaurant amber = new Restaurant("Ambur");
        Chef chef = new Chef(786, "abdul" , amber);
        Waiter waiter = new Waiter(909,"mohammad");
        List<Food> orderOneItems= List.of(new Food(101, "pizza"), new Food(102,"Chicken Biryani"), new Food(103,"Chowmin"));
        List<Food> orderTwoItems= List.of(new Food(104, "burger"), new Food(105,"tea"));

        Order od1 = waiter.createOrder(orderOneItems);
        Order od2 = waiter.createOrder(orderTwoItems);

        waiter.sendOrderToRestaurant(od1, amber);
        waiter.sendOrderToRestaurant(od2, amber);

        chef.prepareOrder();

        waiter.serveOrder(amber);

    }
}
