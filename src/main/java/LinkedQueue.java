import java.util.NoSuchElementException;

/**
 * A generic queue built from singly linked nodes.
 *
 * Representation:
 *   head = the front node (next to be removed)
 *   tail = the rear node (most recently added)
 *   size = the number of elements in the queue
 *
 * Invariants (always true before and after every operation):
 *   1. size is never negative.
 *   2. If size is 0, then head and tail are both null.
 *   3. If size is greater than 0, then head and tail are both not null.
 *   4. If size is 1, then head and tail are the same node.
 *   5. If the queue is nonempty, tail.next is null.
 *   6. The number of nodes you can reach from head equals size.
 *
 * Null elements are allowed. An empty queue is reported with
 * NoSuchElementException, not by returning null.
 */
public class LinkedQueue<E> implements SimpleQueue<E> {

    // One link in the chain. It is private so clients cannot touch the links.
    private static class Node<E> {

        private E element;
        private Node<E> next;

        private Node(E element, Node<E> next) {
            this.element = element;
            this.next = next;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    public LinkedQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void enqueue(E element) {
        Node<E> newNode = new Node<>(element, null);

        if (isEmpty()) {
            // First node is both the front and the rear.
            head = newNode;
            tail = newNode;
        } else {
            // Link the old rear to the new node FIRST, then move tail.
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    @Override
    public E dequeue() {
        ensureNotEmpty();   // check first so a failed call changes nothing

        Node<E> removedNode = head;
        E removed = removedNode.element;

        head = head.next;
        removedNode.next = null;   // cut the old node loose
        size--;

        if (size == 0) {
            tail = null;   // queue is now empty, so tail must not point at the removed node
        }

        return removed;
    }

    @Override
    public E peek() {
        ensureNotEmpty();
        return head.element;   // look only, change nothing
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // Called at the start of dequeue() and peek().
    // Throws before anything is changed.
    private void ensureNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty.");
        }
    }
}
