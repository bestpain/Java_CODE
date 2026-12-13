package Composition;

public class CoffeeMaker extends Machine{
    public void brewCoffee(){
        if(hasWorkToDo) System.out.println("CoffeeMaker Work is being Done");
        else System.out.println("CoffeeMaker Not Started");
    }
}
