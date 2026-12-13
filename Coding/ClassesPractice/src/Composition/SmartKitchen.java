package Composition;

public class SmartKitchen {
    private CoffeeMaker brewMaster;
    private DishWasher dishWasher;
    private Refrigerator iceBox;

    public CoffeeMaker getBrewMaster() {
        return brewMaster;
    }

    public DishWasher getDishWasher() {
        return dishWasher;
    }

    public Refrigerator getIceBox() {
        return iceBox;
    }

    public SmartKitchen(){
        brewMaster = new CoffeeMaker();
        dishWasher = new DishWasher();
        iceBox = new Refrigerator();
    }
    public void addWater(){
        brewMaster.hasWorkToDo = true;
    }
    public void pourMilk(){
        iceBox.hasWorkToDo = true;
    }
    public void loadDishWasher(){
        dishWasher.hasWorkToDo = true;
    }
    public void setKitchenState(boolean coffeeMaker, boolean dishWash , boolean refrigerator){
        brewMaster.hasWorkToDo = coffeeMaker;
        dishWasher.hasWorkToDo = dishWash;
        iceBox.hasWorkToDo = refrigerator;
    }
    public void doKitchenWork(Machine Appliance){
        Appliance.hasWorkToDo = true;
    }

}
