package generics.library.items;

public class DVD extends Item {
    private final int durationMinutes;

    public DVD(String id, String title, int durationMinutes) {
        super(id, title);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", duration=" + durationMinutes + "m}");
    }
}