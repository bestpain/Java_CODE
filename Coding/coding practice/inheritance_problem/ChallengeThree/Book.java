package ChallengeThree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Book extends Item {
    private final List<String> authors;

    public Book(String title, int publishedYear, String[] authors) {
        super(title, publishedYear);
        this.authors = List.copyOf(List.of(authors));
    }

    @Override
    public String toString() {
        return super.toString() + "Authors of this book are %s\n".formatted(String.join(", ",authors));
    }
}
