package Abstract;

public class Clothes extends ProductForSale {
    public Clothes(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    void showDetails() {
        System.out.println("from Clothes class:::" + getClass().getSimpleName());
    }
}
