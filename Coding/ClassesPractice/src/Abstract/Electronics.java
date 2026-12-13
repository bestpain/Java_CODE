package Abstract;

public class Electronics extends ProductForSale{

    public Electronics(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    void showDetails() {
        System.out.println("from Electronics class:::" + getClass().getSimpleName());
    }
}
