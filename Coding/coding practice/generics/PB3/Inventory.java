package generics.PB3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Inventory<T extends Item> {
    private List<T> items;

    Inventory() {
        items = new ArrayList<>();
    }

    public void addItem(T item) {
        items.add(item);
    }

    public T getItem(int index) {
        return items.get(index);
    }

    public void removeItem(T item) {
        items.remove(item);
    }

    public static void printInventory(Inventory<? extends Item> inventory) {
        for (Item item : inventory.items) {
            System.out.println(item);
        }
    }

    public static <T extends Item> void transferItems(Inventory<? extends T> src, Inventory<T> dest) {
        Iterator<? extends T> itemIterator = src.items.iterator();
        while (itemIterator.hasNext()) {
            T item = itemIterator.next();
            itemIterator.remove();
            dest.addItem(item);
        }
    }

//    public static void transferItems(Inventory<? extends Item> src, Inventory<Item> dest) {
//        Iterator<? extends Item> itemIterator = src.items.iterator();
//        while (itemIterator.hasNext()) {
//            Item item = itemIterator.next();
//            itemIterator.remove();
//            dest.addItem(item);
//        }
//    }
}
