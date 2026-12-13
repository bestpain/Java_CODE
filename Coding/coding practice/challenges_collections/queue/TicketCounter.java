package challenges_collections.queue;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TicketCounter {
    private String ticketCounterName;

    public TicketCounter(String ticketCounterName) {
        this.ticketCounterName = ticketCounterName;
    }

    private final Queue<Person> personQueue = new LinkedList<>();

    public void sellTickets() {
        System.out.println(ticketCounterName + " tickets counter opened:::\n");

        while (!personQueue.isEmpty()) {
            Person person = personQueue.poll();
            person.buyTicket();

            if (person.ticketsNeeded()) {
                System.out.println(person.getName() + " buys 1 ticket, " + person.getTickets() + " remaining");
                personQueue.add(person);
            } else {
                System.out.println(person.getName() + " has bought the tickets.");
            }
        }
    }

    public void joinQueue(Person person) {
        personQueue.add(person);
    }
}
