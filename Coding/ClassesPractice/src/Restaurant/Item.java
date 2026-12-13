package Restaurant;

public class Item {
    private String name;
    private String type;
    private double price;
    private String size = "SMALL";

    public Item(String name, String type, double price) {
        this.name = name.toUpperCase();
        this.type = type.toUpperCase();
        this.price = price;
    }

    public String getName() {
        if(type == "DRINK" || type == "SIDES")
            return size+" "+name;
        return name;
    }

    public double getBasePrice(){
        return this.price;
    }

    public double getAdjustedPrice(){
        return getBasePrice() * switch (this.size){
            case "MEDIUM" -> 1.5;
            case "LARGE" -> 2.0;
            default -> 1.0;
        };
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void printItem(String name, double price){
        System.out.printf("Item %20s:%10.2f%n",name,price);
    }

    public void printItem(){
        this.printItem(this.name,getAdjustedPrice());
    }
}

