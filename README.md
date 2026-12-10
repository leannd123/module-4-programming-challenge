# Module 4 Programming Challenge: Linked Queue and Help Desk Application

**Student:** LeAnn Johnson  
**Course:** CSC 223  
**Selected ADT:** Queue (First-In, First-Out)  
**Representation:** Singly linked nodes with head and tail references (`LinkedQueue<E>`)  
**Application:** Help desk request processing  

## Application Description

`RequestProcessingApp` simulates a help desk. Customer requests (`ServiceRequest`) join the back of a `SimpleQueue` as they arrive. The help desk always serves the request at the front, so the request that has waited longest is served first.

A late arrival (R-105) goes behind the requests already waiting. A stack would serve the newest request first, which would not preserve arrival order. The queue's FIFO rule is what makes the program correct.

The application also demonstrates invalid request handling and an attempted dequeue from an empty queue.

## Project Files

| File | Purpose |
|------|---------|
| `src/main/java/SimpleQueue.java` | Generic queue interface |
| `src/main/java/LinkedQueue.java` | Custom singly linked queue implementation |
| `src/main/java/ServiceRequest.java` | Record representing a service request with input validation |
| `src/main/java/RequestProcessingApp.java` | Help desk request processing application |
| `src/test/java/LinkedQueueTest.java` | 19 JUnit 5 tests |
| `analysis.docx` | Written design and complexity analysis |
| `demo-output.png` | Application demonstration screenshot |
| `test-results.png` | JUnit test results screenshot |
| `README.md` | Project documentation and execution instructions |

## Development Environment

- Java: 21.0.6
- JUnit: JUnit 5 (Jupiter)
- IDE: BlueJ 6.0.0
- Language: Java
- Version control: GitHub

## Setting Up the Project in BlueJ

1. Download the repository as a ZIP file.
2. Extract the ZIP file.
3. Open BlueJ and create a new project.
4. Copy the four Java source files from `src/main/java` into the BlueJ project folder.
5. Copy `LinkedQueueTest.java` from `src/test/java` into the same BlueJ project folder.
6. Reopen the BlueJ project if necessary so all five Java files appear.
7. Click **Compile**.

## Running the Application

1. Open the project in BlueJ.
2. Click **Compile**.
3. Right-click `RequestProcessingApp`.
4. Select `void main(String[] args)`.
5. Click **OK**.
6. View the application output in the BlueJ Terminal window.

## Application Demonstration

The application demonstrates:

- Rejecting a request with a blank ID.
- Adding service requests to the queue.
- Checking the number of waiting requests.
- Inspecting the next request without removing it.
- Processing requests in FIFO order.
- Adding a late request behind existing requests.
- Processing all remaining requests.
- Confirming that the queue is empty.
- Handling an attempted removal from an empty queue.

![Application Demonstration](demo-output.png)

## Running the Tests

1. Open the project in BlueJ.
2. Click **Compile**.
3. Click **Run Tests**, or right-click `LinkedQueueTest` and select **Test All**.
4. Review the test results.

### Test Results

| Category | Result |
|----------|--------|
| Total tests | 19 |
| Passed | 19 |
| Errors | 0 |
| Failures | 0 |
| Success rate | 100% |

![JUnit Test Results](test-results.png)

## Testing Coverage

The JUnit test suite verifies:

- A new queue is empty.
- Enqueue increases the queue size.
- Peek returns the front element without changing the size.
- Dequeue follows FIFO ordering.
- Interleaved enqueue and dequeue operations preserve order.
- Removing the only element creates a valid empty queue.
- The queue can be reused after depletion.
- Clear creates a reusable empty queue.
- Empty peek and dequeue operations throw `NoSuchElementException`.
- Failed operations leave the queue unchanged.
- Null elements are supported.
- Repeated one-element cycles remain valid.
- Tail references remain correct after depletion.
- The application serves requests in arrival order.
- Late arrivals are served after existing requests.
- Invalid service request information is rejected.

## Representation and Design Notes

The implementation uses a private static generic node class and maintains three private representation fields:

- `head`: References the first node.
- `tail`: References the last node.
- `size`: Stores the number of elements.

The queue does not use existing Java collection implementations as its internal storage.

Null elements are permitted. Invalid removal or inspection of an empty queue throws `NoSuchElementException` rather than returning null.

The application uses the `SimpleQueue` interface without directly accessing the internal fields of `LinkedQueue`.

## Core Invariants

The implementation maintains the following conditions:

1. Size is never negative.
2. When size is zero, head and tail are both null.
3. When size is greater than zero, head and tail are both non-null.
4. When size is one, head and tail reference the same node.
5. When the queue is nonempty, `tail.next` is null.
6. The number of nodes reachable from head equals size.

## Complexity Summary

| Operation | Time Complexity | Explanation |
|-----------|-----------------|-------------|
| `size()` | O(1) | Returns the stored size field. |
| `isEmpty()` | O(1) | Checks whether size equals zero. |
| `enqueue(E element)` | O(1) | Adds a node using the tail reference. |
| `dequeue()` | O(1) | Removes the front node using the head reference. |
| `peek()` | O(1) | Directly accesses the front element. |
| `clear()` | O(1) | Resets head, tail, and size. |
| Complete application | O(n) | Each request is enqueued and dequeued once. |

The core queue operations have constant-time complexity under the standard operation-cost model. Logical clearing excludes garbage collection costs.

The complete application requires O(n) time and O(n) additional space, assuming request IDs and descriptions have bounded lengths.

## Written Analysis

The complete design and complexity analysis is available in [analysis.docx](analysis.docx).

The analysis addresses:

- ADT selection
- Representation selection
- Core invariants
- Boundary states
- Operation complexity
- Complete application complexity
- Testing evidence
- Representation advantages and limitations

## AI-Use Disclosure

I completed the Java implementation, application, and JUnit tests independently. I used ChatGPT only after completing my work to review it against the assignment rubric, check for potential errors, and identify missing submission requirements. No AI was used to generate my Java code or tests. I independently compiled and tested my program in BlueJ, with all 19 tests passing and zero errors or failures. I take responsibility for my submitted work.

## GitHub Repository

https://github.com/leannd123/module-4-programming-challenge

## Author

LeAnn Johnson  
CSC 223  
Module 4 Programming Challenge
