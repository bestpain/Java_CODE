package generics.library.util;


import generics.library.items.Item;
import generics.library.model.LibraryItem;
import generics.library.model.Shelf;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class LibraryUtils {
    private LibraryUtils() {}

    public static void transferItems(List<? extends Item> src, List<? super Item> dest) {
        dest.addAll(src);
        src.clear();
    }

    public static <T extends Item> Optional<T> findByTitle(List<T> items, String title) {
        return items.stream().filter(i -> i.getTitle().equalsIgnoreCase(title)).findFirst();
    }

    public static <T extends Item> Comparator<T> compareByTitleThen(Comparator<T> secondary) {
        return Comparator.comparing((T i) -> i.getTitle(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(secondary);
    }

    public static <T extends Item> void sortShelf(Shelf<T> shelf, Comparator<T> cmp) {
        List<LibraryItem<T>> sorted = shelf.items().stream()
                .sorted(Comparator.comparing(LibraryItem::getItem, cmp))
                .toList();

        try {
            java.lang.reflect.Field f = Shelf.class.getDeclaredField("slots");
            f.setAccessible(true);
            @SuppressWarnings("unchecked")
            List<LibraryItem<T>> slots = (List<LibraryItem<T>>) f.get(shelf);
            slots.clear();
            slots.addAll(sorted);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}