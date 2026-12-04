public class SeatQueue {

    // kuyruk elemanları
    private static class Node {
        SeatRequest data;
        Node next;

        Node(SeatRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public SeatQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // yenı koltugu kuyrugun sonuna ekler
    public void enqueue(SeatRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    //  FIFO
    public SeatRequest dequeue() {
        if (front == null) {
            return null;
        }
        SeatRequest removedData = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        count--;
        return removedData;
    }

    // kuyruktakı talep sayısını dondurur
    public int size() {
        return count;
    }

    // kuyruktakı tum bekleyenler
    public void printQueue() {
        if (front == null) {
            System.out.println("Seat waiting queue is empty.");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}