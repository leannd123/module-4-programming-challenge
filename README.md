# Module 4 Programming Challenge: Linked Queue and Help Desk Application

**Student:** LeAnn Johnson
**Selected ADT:** Queue (first-in, first-out)
**Representation:** Singly linked nodes with head and tail references (`LinkedQueue<E>`)
**Application:** Help desk request processing

## Application Description
`RequestProcessingApp` simulates a help desk. Customer requests (`ServiceRequest`)
join the back of a `SimpleQueue` as they arrive. The help desk always serves the
request at the front, so the request that has waited longest is served first.
A late arrival (R-105) goes behind the requests already waiting. A stack would
serve it first, which would be unfair, so the queue's FIFO rule is what makes the
program correct. The program also shows a rejected invalid request (blank ID) and
a dequeue from an empty queue.

## Files
| File | Purpose |
|------|---------|
| `src/main/java/SimpleQueue.java` | Generic queue interface |
| `src/main/java/LinkedQueue.java` | Linked implementation (my own, no Java collections) |
| `src/main/java/ServiceRequest.java` | Record for one request; rejects blank fields |
| `src/main/java/RequestProcessingApp.java` | The application |
| `src/test/java/LinkedQueueTest.java` | 19 JUnit 5 tests |
| `analysis.docx` | Written design and complexity analysis |

## Versions
- Java: [FILL IN, e.g. Java 21, whatever BlueJ shows under Help > About BlueJ]
- JUnit: JUnit 5 (Jupiter), the version built into BlueJ
- IDE: BlueJ

## Running the Application
1. Open the project in BlueJ and click **Compile**.
2. Right-click `RequestProcessingApp` and choose `void main(String[] args)`.
3. Click OK. The output appears in the Terminal window.

![Demo output](demo-output.png)

## Running the Tests
In BlueJ, click **Run Tests**, or right-click `LinkedQueueTest` and choose **Test All**.
Result: **19 tests, 0 errors, 0 failures.**

![All 19 tests passing](test-results.png)

## What the Tests Cover
- new queue is empty; enqueue increases size
- peek returns the front without changing size
- dequeue follows FIFO order, including interleaved enqueue and dequeue
- removing the only element gives a valid empty queue
- reuse after depletion, and `clear` followed by enqueue
- `dequeue` and `peek` on an empty queue throw `NoSuchElementException`
- failed operations leave the queue unchanged and usable
- null elements are allowed
- linked-specific: 100 repeated one-element cycles, and a correct tail after depletion
- application: arrival order, late arrival served last, empty queue, and blank
  ID or description rejected

## Design Notes
- Null elements are allowed. An empty queue is reported by throwing
  `NoSuchElementException`, never by returning null.
- `Node` is a private static nested class, so clients cannot touch the links.
- The application only uses the `SimpleQueue` interface, never `LinkedQueue`'s fields.

## AI-Use Disclosure
## AI-Use Disclosure

I completed the Java implementation, application, and JUnit tests independently. I used ChatGPT only after completing my work to review it against the assignment rubric, check for potential errors, and identify missing submission requirements. No AI was used to generate my Java code or tests. I independently compiled and tested my program in BlueJ, with all 19 tests passing and zero errors or failures. I take responsibility for my submitted work.
