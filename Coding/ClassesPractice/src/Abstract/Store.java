package Abstract;

import Restaurant.Order;

import java.util.ArrayList;

class Store {
    private record Order(int quantity, ProductForSale product) {}
    private ArrayList<ProductForSale> products;
    private static ArrayList<Order> orders = new ArrayList<>();
    public static void main(String[] args) {
        ProductForSale p1= new Clothes("tshirt",450.50, "polo t-shirt");
        ProductForSale p2= new Electronics("earphone",700, "wireless");

        addItemToOrder(p1);
        addItemToOrder(p2);

        p1.showDetails();
        p2.showDetails();

        System.out.println(p1.getSalesPrice(10));
        p2.printPricedItem(5);

        viewOrder(orders);
    }

    public static void addItemToOrder(ProductForSale product){
        Order order = new Order(1 , product);
        orders.add(order);
    }

    public static void viewOrder(ArrayList<Order> orders){
        for(Order od : orders){
            od.product.printPricedItem(1);
        }
    }

}