package challenges_SOLID.singleResponsibility.valid;

import java.util.List;

public class Order {
    private static int currentOrder = 0;

    private final List<Food> orderItems;
    private OrderStatus status;
    private int orderId;

    public Order(List<Food> orderItems){
        this.orderItems = orderItems;
        this.orderId = ++currentOrder;
        this.status = OrderStatus.CREATED;
    }

    public List<Food> getItemsInOrder(){
        return List.copyOf(orderItems);
    }

    public OrderStatus getStatus(){
        return this.status;
    }

    public void markCompleted(){
        if (this.getStatus() != OrderStatus.SERVED) {
            throw new IllegalStateException(
                    "Only served orders can be marked completed."
            );
        }
        this.status = OrderStatus.COMPLETED;
    }

    public void markCooked(){
        if (this.getStatus() != OrderStatus.PREPARING) {
            throw new IllegalStateException(
                    "Only preparing orders can be marked cooked."
            );
        }
        this.status = OrderStatus.COOKED;
    }

    public void markServed(){
        if (this.getStatus() != OrderStatus.COOKED) {
            throw new IllegalStateException(
                    "Only cooked orders can be marked served."
            );
        }
        this.status = OrderStatus.SERVED;
    }
    public void markPreparing(){
        if (this.getStatus() != OrderStatus.CREATED) {
            throw new IllegalStateException(
                    "Only created orders can be marked preparing."
            );
        }
        this.status = OrderStatus.PREPARING;
    }

    public int getOrderId(){
        return this.orderId;
    }
}
