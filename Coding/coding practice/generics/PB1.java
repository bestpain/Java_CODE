package generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Food {
    private String name;

    Food(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Vegetable extends Food {
    Vegetable(String name) {
        super(name);
    }
}

class Fruit extends Food {
    Fruit(String name) {
        super(name);
    }
}

class Box<T> {
    private List<T> items;

    Box() {
        this.items = new ArrayList<>();
    }

    public void addItemToBox(T item) {
        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }
}

public class PB1 {
    public static void main(String[] args) {

//        Box<Fruit> fruitBox = new Box<>();
//        Box<Food> foodBox = fruitBox; // ❌ Compile-time error

        Box<Fruit> fruitBox = new Box<>();
        fruitBox.addItemToBox(new Fruit("Apple"));

        Box<Food> box = new Box<>();
        Food f1 = new Fruit("Banana");
        Food f2 = new Fruit("Apple");
        Food f3 = new Vegetable("Onion");
        Food f4 = new Vegetable("Potato");

        Box<Food> wildcardBox = new Box<>();
        addFruitsToBox(f1,wildcardBox);
        addFruitsToBox(f2,wildcardBox);
        addFruitsToBox(f3,wildcardBox);
        addFruitsToBox(f4,wildcardBox);


//        addFruitsToBox(f1, box);
        wildcardBox.getItems().forEach(i-> System.out.println(i.getName()));

    }

    //reference error here
//    public static void addFruitsToBox(Fruit food, Box box) {
//        box.addItemToBox(food);
//    }

    public static void addFruitsToBox(Food food, Box<? super Food> box) {
        box.addItemToBox(food);
    }
}
