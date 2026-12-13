package challenges_datamanpulations.phase3;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Customer> customers = List.of(
                new Customer(1L, "Rahul", "rahul@gmail.com"),
                new Customer(2L, "Priya", "priya@gmail.com"),
                new Customer(3L, "Amit", "amit@gmail.com"),
                new Customer(4L, "Sneha", "sneha@gmail.com")
        );

        List<Order> orders = List.of(
                new Order(101L, 1L, "COMPLETED", 1200.0),
                new Order(102L, 1L, "COMPLETED", 800.0),
                new Order(103L, 1L, "CANCELLED", 500.0),

                new Order(104L, 2L, "COMPLETED", 2500.0),
                new Order(105L, 2L, "COMPLETED", 1500.0),

                new Order(106L, 3L, "CANCELLED", 700.0),
                new Order(107L, 3L, "COMPLETED", 3000.0),

                new Order(108L, 4L, "COMPLETED", 400.0)
        );

        System.out.println(generateCustomerSalesReport(customers, orders));
    }

    public static List<CustomerSalesReport> generateCustomerSalesReport(List<Customer> customers, List<Order> orders) {

        Map<Long, CustomerSaleReport> customerSaleReportMapPerUser = orders.stream().filter(order -> order.status().equals("COMPLETED")).collect(Collectors.groupingBy(
                Order::customerId, Collectors.collectingAndThen(Collectors.summarizingDouble(Order::amount), ordersSummary ->
                        new CustomerSaleReport(ordersSummary.getSum(), ordersSummary.getCount(), ordersSummary.getAverage())
                )));

        List<CustomerSalesReport> customerSalesReportList = customers.stream().map(customer -> {
            CustomerSaleReport customerSaleReport = customerSaleReportMapPerUser.get(customer.id());
            return new CustomerSalesReport(
                    customer.id(), customer.name(), customer.email(), customerSaleReport.totalSpent(), customerSaleReport.totalOrders(), customerSaleReport.averageOrderValue()
            );
        }).toList();

        return customerSalesReportList;

    }
}
