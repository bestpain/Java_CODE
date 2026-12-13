package ChallengeThree;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Item> libraryItems;
    private final String libraryName;
    private final String libraryLocation;

    public Library(String name,String location){
        libraryName = name;
        libraryLocation = location;
        libraryItems = new ArrayList<>();
    }

    public void addItems(Item item){
        libraryItems.add(item);
    }

    public List<Item> viewItem(){
        return List.copyOf(libraryItems);
    }

    @Override
    public String toString() {
        return "Library Name: %s, Location: %s, Total Items: %d".formatted(
                libraryName, libraryLocation, libraryItems.size()
        );
    }
}
