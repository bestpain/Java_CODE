package challenges_collections.queue;

public class Person {
    private String name;
    private int tickets;

    public Person(String name, int tickets) {
        this.name = name;
        this.tickets = tickets;
    }

    public String getName() {
        return name;
    }

    public int getTickets() {
        return tickets;
    }

    public boolean ticketsNeeded() {
        return tickets > 0;
    }

    public void buyTicket() {
        --tickets;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", tickets=" + tickets +
                '}';
    }
}
