package generics.pb2;

import generics.pb2.entity.Item.Item;

import java.util.*;

public class LibraryItem <T extends Item>{
    private Random randomInt;
    private Map<Integer , T> itemList;

    LibraryItem(){
        randomInt = new Random();
        itemList = new HashMap<>();
    }

    public int getRandomInt() {
        return randomInt.nextInt();
    }

    static void transferItems(List<? extends Item> src, List<? super Item> dest){

    }

    static <T extends Item> Optional<? extends Item> findByTitle(List<? extends Item> items, String target){
        return items.stream().filter(item -> item.getTitle().equals(target)).findFirst();
    }
}
