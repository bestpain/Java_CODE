package Abstract;

abstract class ProductForSale {
    private String type;
    private  double price;
    private String description;

    public ProductForSale(String type, double price, String description){
            this.type = type;
            this.price = price;
            this.description = description;
    }

    public double getSalesPrice(int quantity){
        return this.price* quantity;
    }

    public void printPricedItem(int quantity){
        System.out.printf("Item %s Quantity %d Price %f\n" , type,quantity,getSalesPrice(quantity));
    }

    abstract void showDetails();
}
