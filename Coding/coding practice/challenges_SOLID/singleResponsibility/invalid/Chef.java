package challenges_SOLID.singleResponsibility.invalid;


import java.util.ArrayList;
import java.util.List;

record Food(int id, String foodName) {
};

enum OrderStatus {
    CREATED, COOKING, PREPARED, SERVED, CANCELLED
};

public class Chef {
    private final List<Food> order = new ArrayList<>();
    private OrderStatus status = OrderStatus.CREATED;

    public void cookFood() {
        if (status == (OrderStatus.SERVED) || status == (OrderStatus.PREPARED))
            throw new IllegalStateException("Order Already Prepared");
        if (order.isEmpty()) throw new IllegalStateException("No item in order");
        status = OrderStatus.COOKING;
        for (Food food : order) {
            try {
                System.out.println("Cooking " + food.foodName());
                Thread.sleep(2000);
                System.out.println(food.foodName() + " " + "is ready.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                status = OrderStatus.CANCELLED;
                throw new RuntimeException(e);
            }
        }
        status = OrderStatus.PREPARED;
        System.out.println("Order Prepared");
    }

    public void takeOrder(List<Food> items) {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Order can not be modified.");
        }
        order.addAll(items);
    }

    public void serveFood() {
        if (status == (OrderStatus.PREPARED)) {
            status = OrderStatus.SERVED;
            System.out.println("Food was served");
        } else {
            throw new IllegalStateException("Food not prepared");
        }
    }
}
