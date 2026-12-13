package generics.library;

import generics.library.items.Book;
import generics.library.items.Magazine;
import generics.library.model.LibraryItem;

import java.util.Arrays;

public class TypeErasureDemo {
    public static void run() {
        LibraryItem<Book> lb = new LibraryItem<>("LB1", new Book("B1", "Clean Code", "Robert Martin"));
        LibraryItem<Magazine> lm = new LibraryItem<>("LM1", new Magazine("M1", "Java Mag", "Oracle"));

        System.out.println("\n-- Type Erasure Demo --");
        System.out.println("Same runtime class? " + (lb.getClass() == lm.getClass()));
        Arrays.stream(lb.getClass().getTypeParameters())
                .forEach(tp -> System.out.println("Type param: " + tp.getName()));
    }
}