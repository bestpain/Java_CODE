package interface_tut;

public abstract class Animal {
    public void eat(){
        System.out.println(getClass().getSimpleName()+ " eats.");
    }
    public abstract void move();
}
