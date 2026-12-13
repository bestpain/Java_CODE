package challenges_SOLID.singleResponsibility.valid;

import java.util.List;

public class Waiter extends Employee {

    public Waiter(int id, String name) {
        super(id, name);
    }

    public Order createOrder(List<Food> items) {
        return new Order(items);
    }

    public void sendOrderToRestaurant(Order od, Restaurant restaurant) {
        restaurant.addOrderToQueue(od);
    }

    public void serveOrder(Restaurant restaurant) {
        while (true) {
            Order preparedOrder = restaurant.getPreparedOrder();
            if (preparedOrder == null) break;
            preparedOrder.markServed();
            System.out.println("Order with id " + preparedOrder.getOrderId() + " has been served.");
            restaurant.markOrderAsComplete(preparedOrder);
        }
    }
}
