package generics.PB3;

public abstract class Item {
    private String name;
    private double price;

    Item(String name, double price){
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public String getName() {
        return name;
    }
}
