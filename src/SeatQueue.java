
package cinema;

public class SeatQueue {

    private SeatRequestNode front;
    private SeatRequestNode rear;
    private int count;

    public SeatQueue() {
        front = null;
        rear = null;
        count = 0;
    }
//add request
    public void enqueue(SeatRequest request) {
        SeatRequestNode newNode = new SeatRequestNode(request);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        count++;
    }

    public SeatRequest dequeue() {
        if (front == null) {
            return null;
        }

        SeatRequest removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;
        return removed;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        SeatRequestNode temp = front;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
