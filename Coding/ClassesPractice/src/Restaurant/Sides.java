package Restaurant;

public class Sides{
    public Sides(String type){
//        super(type,getPriceByType(type));
    }

    public static double getPriceByType(String type){
        return switch (type.toLowerCase()){
            case "fries" -> 100;
            case "taco" -> 150;
            case "pasta" -> 200;
            default -> 0;
        };
    }
}
