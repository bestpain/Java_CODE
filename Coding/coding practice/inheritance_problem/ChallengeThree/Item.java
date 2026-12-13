package ChallengeThree;

public abstract class Item {
    private final String title;
    private final int publishedYear;

    public Item(String title, int publishedYear){
        this.title = title;
        this.publishedYear = publishedYear;
    }

    @Override
    public String toString() {
        return "Details of item is %s and published year was %d\n".formatted(title,publishedYear);
    }
}
