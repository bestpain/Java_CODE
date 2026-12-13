package challenges_datamanpulations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Orderr {
    private Long id;
    private Long customerId;
    private List<Product> products;

    public Orderr(Long id, Long customerId, List<Product> products) {
        this.id = id;
        this.customerId = customerId;
        this.products = products;
    }

    // constructor + getters

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", products=" + products +
                '}';
    }
}

class Product {
    private String name;
    private String category;
    private int quantity;

    public Product(String name, String category, int quantity) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

// constructor + getters

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}

public class Q3 {
    public static void main(String[] args) {
        List<Orderr> orders = List.of(
                new Orderr(
                        101L,
                        1L,
                        List.of(
                                new Product("Laptop", "Electronics", 1),
                                new Product("Mouse", "Electronics", 2)
                        )
                ),

                new Orderr(
                        102L,
                        2L,
                        List.of(
                                new Product("Keyboard", "Electronics", 1),
                                new Product("Notebook", "Stationery", 3)
                        )
                ),

                new Orderr(
                        103L,
                        1L,
                        List.of(
                                new Product("Monitor", "Electronics", 1),
                                new Product("Notebook", "Stationery", 2)
                        )
                )
        );
       Map<Long, List<Orderr>> ordersById =  orders.stream().collect(Collectors.groupingBy(orderr -> orderr.getCustomerId(), Collectors.toList()));
//       ordersById.entrySet().stream().flatMap( entry -> entry.getValue().stream().flatMap(o -> o.getProducts())).toList();
//        System.out.println(ordersById);

        int[][] input = new int[][]{{4,7},{1,4}};
        Arrays.sort(input , Comparator.comparingInt(a->a[0]));
        System.out.println(Arrays.deepToString(input));
    }
}
