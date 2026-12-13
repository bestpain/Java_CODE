package Restaurant;

public class Drink {
    public Drink(String type, String size){
//        super(type,getPriceByType(type));
//        this.setSize(size);
    }

    public static double getPriceByType(String type){
        return switch (type.toLowerCase()){
            case "cocacola" -> 20;
            case "pepsi" -> 15;
            case "beer" -> 140;
            default -> 0;
        };
    }
}
