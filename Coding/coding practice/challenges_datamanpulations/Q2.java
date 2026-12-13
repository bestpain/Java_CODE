package challenges_datamanpulations;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Order {
    private Long id;
    private Long customerId;
    private String product;
    private double amount;
    private String status;

    // constructor, getters

    public Order(Long id, Long customerId, String product, double amount, String status) {
        this.id = id;
        this.customerId = customerId;
        this.product = product;
        this.amount = amount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getProduct() {
        return product;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", product='" + product + '\'' +
                ", amount=" + amount +
                ", status='" + status + '\'' +
                '}';
    }
}

class CustomerSummary {
    private Long customerId;
    private double totalSpent;
    private long orderCount;

    public CustomerSummary(Long customerId, double totalSpent, long orderCount) {
        this.customerId = customerId;
        this.totalSpent = totalSpent;
        this.orderCount = orderCount;
    }

    @Override
    public String toString() {
        return "CustomerSummary{" +
                "customerId=" + customerId +
                ", totalSpent=" + totalSpent +
                ", orderCount=" + orderCount +
                '}';
    }
}

record OrderSummary(double totalAmount, long orderCount){};

public class Q2 {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(101L, 1L, "Laptop", 80000, "COMPLETED"),
                new Order(102L, 2L, "Mouse", 1500, "COMPLETED"),
                new Order(103L, 1L, "Keyboard", 3000, "COMPLETED"),
                new Order(104L, 3L, "Monitor", 25000, "CANCELLED"),
                new Order(105L, 2L, "Laptop Stand", 4000, "COMPLETED"),
                new Order(106L, 1L, "Headphones", 5000, "CANCELLED"),
                new Order(107L, 3L, "Keyboard", 3000, "COMPLETED")
        );

        System.out.println(getCompletedOrdersByCustomerId(orders));
        System.out.println(getTotalSpendingPerCustomer(orders));
        System.out.println(getOrderSummaryReport(orders));
    }

    public static Map<Long, List<Order>> getCompletedOrdersByCustomerId(List<Order> orders){
        return orders.stream().filter(order -> order.getStatus().equals("COMPLETED")).collect(Collectors.groupingBy(
                order -> order.getCustomerId(),
                Collectors.toList()
        ));
    }

    public static Map<Long, Double> getTotalSpendingPerCustomer(List<Order> orders){
        return orders.stream().filter(order -> "COMPLETED".equals(order.getStatus())).collect(
                Collectors.groupingBy(order -> order.getCustomerId(), Collectors.summingDouble(o -> o.getAmount()))
        );
    }

    public static List<CustomerSummary> getOrderSummaryReport(List<Order> orders){
        Map<Long, OrderSummary> orderSummary =  orders.stream().filter(order -> "COMPLETED".equals(order.getStatus())).collect(
                Collectors.groupingBy(o -> o.getCustomerId(), Collectors.collectingAndThen(
                        Collectors.summarizingDouble(order -> order.getAmount()),
                        (doubleSummaryStatistics -> new OrderSummary(doubleSummaryStatistics.getSum(), doubleSummaryStatistics.getCount()))))
        );

        return  orderSummary.entrySet().stream().map(longOrderSummaryEntry -> new CustomerSummary(longOrderSummaryEntry.getKey(),
                longOrderSummaryEntry.getValue().totalAmount(), longOrderSummaryEntry.getValue().orderCount())).toList();
    }
}
