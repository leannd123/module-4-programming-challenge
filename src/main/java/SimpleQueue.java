import java.util.NoSuchElementException;

/**
 * A first-in, first-out (FIFO) queue.
 * New elements enter at the rear. Elements leave from the front.
 * Null elements are allowed.
 * peek() and dequeue() throw NoSuchElementException when the queue is empty.
 */
public interface SimpleQueue<E> {

    int size();

    boolean isEmpty();

    void enqueue(E element);

    E dequeue();

    E peek();

    void clear();
}
