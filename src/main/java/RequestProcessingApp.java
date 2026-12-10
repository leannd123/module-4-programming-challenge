/**
 * A help desk that serves customer requests in the order they arrive.
 * This only works correctly because the collection is FIFO:
 * the request that has waited longest is always served first.
 * A stack would serve the newest request first, which would be unfair.
 */
public class RequestProcessingApp {

    /**
     * Serves every waiting request, front to rear.
     * Returns the IDs in the order they were served, e.g. "R-101, R-102".
     */
    public static String processAll(SimpleQueue<ServiceRequest> waiting) {
        StringBuilder order = new StringBuilder();

        while (!waiting.isEmpty()) {
            ServiceRequest next = waiting.dequeue();
            System.out.println("  Serving " + next.id() + ": " + next.description());

            if (order.length() > 0) {
                order.append(", ");
            }
            order.append(next.id());
        }

        return order.toString();
    }

    public static void main(String[] args) {
        // The variable's type is the interface. We never touch LinkedQueue's fields.
        SimpleQueue<ServiceRequest> waiting = new LinkedQueue<>();

        System.out.println("=== Help Desk Request Processing ===");

        // Invalid input: a request with a blank ID is rejected.
        try {
            new ServiceRequest("", "Printer is jammed");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected bad request: " + e.getMessage());
        }

        // Requests arrive and join the back of the line.
        waiting.enqueue(new ServiceRequest("R-101", "Password reset"));
        waiting.enqueue(new ServiceRequest("R-102", "Account access"));
        waiting.enqueue(new ServiceRequest("R-103", "Email not syncing"));
        waiting.enqueue(new ServiceRequest("R-104", "Software install"));
        System.out.println("Waiting requests: " + waiting.size());
        System.out.println("Next to serve: " + waiting.peek().id());

        // Serve two requests from the front.
        System.out.println("Serving two requests:");
        for (int i = 0; i < 2; i++) {
            ServiceRequest next = waiting.dequeue();
            System.out.println("  Serving " + next.id() + ": " + next.description());
        }

        // A new request arrives. It goes to the BACK, behind R-103 and R-104.
        waiting.enqueue(new ServiceRequest("R-105", "VPN problem"));
        System.out.println("R-105 arrived. Waiting: " + waiting.size()
                + ", next to serve: " + waiting.peek().id());

        // Serve everyone who is left.
        System.out.println("Serving the rest:");
        String order = processAll(waiting);
        System.out.println("Served in this order: " + order);
        System.out.println("Queue empty? " + waiting.isEmpty());

        // Boundary case: serving from an empty queue.
        try {
            waiting.dequeue();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Nothing left to serve: " + e.getMessage());
        }
    }
}
