package generics.library;


import generics.library.items.Book;
import generics.library.model.LibraryItem;
import generics.library.model.Shelf;
import generics.library.repo.BookRepository;
import generics.library.util.LibraryReport;
import generics.library.util.LibraryUtils;

import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        BookRepository bookRepo = new BookRepository();
        bookRepo.save(new Book("B1", "Clean Code", "Robert Martin"));
        bookRepo.save(new Book("B2", "Effective Java", "Joshua Bloch"));

        Shelf<Book> shelf = new Shelf<>("S1");
        bookRepo.findAll().forEach(b -> shelf.add(new LibraryItem<>("L-" + b.getId(), b)));

        LibraryUtils.findByTitle(bookRepo.findAll(), "Effective Java")
                .ifPresent(b -> System.out.println("Found: " + b));

        LibraryUtils.sortShelf(shelf, LibraryUtils.compareByTitleThen(
                Comparator.comparing(Book::getAuthor)
        ));
        System.out.println("\nSorted shelf:");
        shelf.items().forEach(System.out::println);

        LibraryReport report = new LibraryReport(new String[]{"A", "B", "C"});
        System.out.println("\n--- Report ---\n" + report);

        TypeErasureDemo.run();
    }
}