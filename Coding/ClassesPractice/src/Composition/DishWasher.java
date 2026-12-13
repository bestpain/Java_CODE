package Composition;

public class DishWasher extends Machine{
    public void doDishes(){
        if(hasWorkToDo) System.out.println("DishWasher Work is being Done");
        else System.out.println("DishWasher Not Started");
    }
}
