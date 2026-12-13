package challenges_collections.queue;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("John", 2);
        Person p2 = new Person("Alice", 3);
        Person p3 = new Person("Bob", 1);

        TicketCounter ticketCounter = new TicketCounter("Inox");
        ticketCounter.joinQueue(p1);
        ticketCounter.joinQueue(p2);
        ticketCounter.joinQueue(p3);

        ticketCounter.sellTickets();

    }
}
