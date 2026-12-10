import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

/**
 * Tests for LinkedQueue and for the request-processing application.
 * All test methods are public so BlueJ can find them.
 */
public class LinkedQueueTest {

    // ---------- Basic behavior ----------

    @Test
    public void newQueueIsEmpty() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    public void enqueueIncreasesSize() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        queue.enqueue("A");
        assertEquals(1, queue.size());

        queue.enqueue("B");
        assertEquals(2, queue.size());
        assertFalse(queue.isEmpty());
    }

    @Test
    public void peekReturnsFrontWithoutChangingSize() {
        SimpleQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");

        assertEquals("A", queue.peek());
        assertEquals(2, queue.size());
        assertEquals("A", queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    public void dequeueFollowsFifoOrder() {
        SimpleQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    // ---------- Boundary states: one element, depletion, reuse ----------

    @Test
    public void dequeueOnlyElementCreatesEmptyQueue() {
        SimpleQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");

        assertEquals("A", queue.dequeue());
        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void queueCanBeReusedAfterDepletion() {
        SimpleQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");

        assertEquals("A", queue.dequeue());
        assertTrue(queue.isEmpty());

        queue.enqueue("B");

        assertEquals("B", queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    public void clearCreatesReusableEmptyQueue() {
        SimpleQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());

        queue.enqueue("D");

        assertEquals("D", queue.peek());
        assertEquals(1, queue.size());
        assertEquals("D", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    // ---------- Empty-queue failures ----------

    @Test
    public void dequeueOnEmptyQueueThrows() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
    }

    @Test
    public void peekOnEmptyQueueThrows() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        assertThrows(NoSuchElementException.class, () -> queue.peek());
    }
  
    // ---------- Failed operations, nulls, linked-specific boundaries ----------

    @Test
    public void failedOperationsLeaveQueueUnchanged() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
        assertThrows(NoSuchElementException.class, () -> queue.peek());

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());

        // The queue must still work normally after the failures.
        queue.enqueue("A");

        assertEquals("A", queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    public void nullElementsAreAllowed() {
        SimpleQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.enqueue(null);
        queue.enqueue("C");

        assertEquals(3, queue.size());
        assertEquals("A", queue.dequeue());
        assertNull(queue.peek());
        assertNull(queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void interleavedEnqueueAndDequeueKeepOrder() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        queue.enqueue("10");
        queue.enqueue("20");
        assertEquals("10", queue.dequeue());
        queue.enqueue("30");
        queue.enqueue("40");

        assertEquals("20", queue.peek());
        assertEquals("20", queue.dequeue());
        assertEquals("30", queue.dequeue());
        assertEquals("40", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void repeatedSingleElementCyclesStayValid() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        for (int i = 0; i < 100; i++) {
            String value = "item" + i;

            queue.enqueue(value);

            assertEquals(1, queue.size());
            assertEquals(value, queue.peek());
            assertEquals(value, queue.dequeue());
            assertTrue(queue.isEmpty());
        }
    }

    @Test
    public void tailIsCorrectAfterDepletion() {
        SimpleQueue<String> queue = new LinkedQueue<>();

        queue.enqueue("A");
        assertEquals("A", queue.dequeue());   // queue is now empty

        queue.enqueue("B");
        queue.enqueue("C");                   // must link after B, not after the old A

        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    // ---------- Application tests ----------

    @Test
    public void appServesRequestsInArrivalOrder() {
        SimpleQueue<ServiceRequest> waiting = new LinkedQueue<>();
        waiting.enqueue(new ServiceRequest("R-1", "Password reset"));
        waiting.enqueue(new ServiceRequest("R-2", "Account access"));
        waiting.enqueue(new ServiceRequest("R-3", "Email problem"));

        String order = RequestProcessingApp.processAll(waiting);

        assertEquals("R-1, R-2, R-3", order);
        assertTrue(waiting.isEmpty());
    }

    @Test
    public void lateArrivalIsServedLast() {
        SimpleQueue<ServiceRequest> waiting = new LinkedQueue<>();
        waiting.enqueue(new ServiceRequest("R-1", "Password reset"));
        waiting.enqueue(new ServiceRequest("R-2", "Account access"));

        assertEquals("R-1", waiting.dequeue().id());

        waiting.enqueue(new ServiceRequest("R-3", "VPN problem"));

        assertEquals("R-2, R-3", RequestProcessingApp.processAll(waiting));
    }

    @Test
    public void processingAnEmptyQueueServesNobody() {
        SimpleQueue<ServiceRequest> waiting = new LinkedQueue<>();

        assertEquals("", RequestProcessingApp.processAll(waiting));
        assertTrue(waiting.isEmpty());
    }

    @Test
    public void serviceRequestRejectsBlankId() {
        assertThrows(IllegalArgumentException.class,
                () -> new ServiceRequest("  ", "Printer is jammed"));
    }

    @Test
    public void serviceRequestRejectsBlankDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new ServiceRequest("R-1", ""));
    }
}
