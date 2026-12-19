public class CancellationStack {

    // stack dugum
    private static class Node {
        CancellationRecord data;
        Node next;

        Node(CancellationRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public CancellationStack() {
        this.top = null;
    }

    // lıfo yenı dugum
    public void push(CancellationRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }


    public CancellationRecord pop() {
        if (top == null) {
            return null;
        }
        CancellationRecord poppedData = top.data;
        top = top.next;
        return poppedData;
    }


    public CancellationRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    //ustten alta
    public void printStack() {
        if (top == null) {
            System.out.println("No cancellation records in stack.");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}