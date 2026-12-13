package Composition;

public class Refrigerator extends Machine{
    public void orderFood(){
        if(hasWorkToDo) System.out.println("Refrigerator Work is being Done");
        else System.out.println("Refrigerator Not Started");

    }
}
