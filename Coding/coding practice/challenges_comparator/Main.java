package challenges_comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class BookComparator implements Comparator<Book> {

    @Override
    public int compare(Book o1, Book o2) {
        int result = o1.getTitle().compareToIgnoreCase(o2.getTitle());
        if (result == 0) {
            int sortAuthor = o1.getAuthor().compareTo(o2.getAuthor());
            if (sortAuthor == 0) {
                return Integer.compare(o1.getYearPublished(), o2.getYearPublished());
            } else return sortAuthor;
        } else return result;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book("Java Programming", "Alice", 2015),
                new Book("Effective Java", "Bob", 2010),
                new Book("Java Programming", "Charlie", 2012),
                new Book("Data Structures", "Alice", 2018)
        );

        Comparator<Book> bookComparator = new BookComparator();
        books.sort(bookComparator);

        //book comparator lambda
        books.sort((b1,b2)->b1.getTitle().compareTo(b2.getTitle()));

        System.out.println("-------------");
        books.sort(Comparator.comparing(Book::getTitle).thenComparing(Book::getAuthor).thenComparing(Book::getYearPublished));

        Comparator<Book> bookComparatorChaining =
                Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Book::getAuthor)
                        .thenComparingInt(Book::getYearPublished);
        books.sort(bookComparatorChaining);

        books.forEach(i -> System.out.println(i));
    }
}
