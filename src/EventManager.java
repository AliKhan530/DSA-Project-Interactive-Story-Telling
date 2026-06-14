import java.util.LinkedList;
import java.util.Queue;

public class EventManager {
    private Queue<String> events;

    public EventManager() {
        events = new LinkedList<>();
    }

    public void addEvent(String event) {
        events.offer(event);
    }

    public void displayEvents() {

        System.out.println("\n===== INVESTIGATION EVENTS =====");

        Queue<String> temp = new LinkedList<>(events);
        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }
}