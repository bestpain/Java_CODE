package challenges_SOLID.singleResponsibility.valid;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Restaurant {
    private final String name;
    private Queue<Order> ordersQueue = new LinkedList<>();
    private final List<Order> completedOrders = new ArrayList<>();
    private final List<Order> cancelledOrders = new ArrayList<>();
    private final Queue<Order> preparedOrders = new LinkedList<>();

    public Restaurant(String name) {
        this.name = name;
    }

    public void addOrderToQueue(Order od) {
        ordersQueue.offer(od);
    }

    public Order getNextPendingOrder() {
        return ordersQueue.poll();
    }

    public void markOrderAsComplete(Order od) {
        od.markCompleted();
        completedOrders.add(od);
    }

    public void markOrderAsPrepared(Order od) {
        preparedOrders.offer(od);
    }

    public Order getPreparedOrder() {
        return preparedOrders.poll();
    }

    public boolean hasMorePreparedOrder() {
        return !preparedOrders.isEmpty();
    }
}
