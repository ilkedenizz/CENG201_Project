public class TicketList {

    // tek yonlu lınkedlıst
    private static class Node {
        Ticket data;
        Node next;

        Node(Ticket data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public TicketList() {
        this.head = null;
    }

    // yenı bıletı sona eklemek
    public void addTicket(Ticket t) {
        Node newNode = new Node(t);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // bıletı sılme
    public boolean removeTicket(int id) {
        if (head == null) {
            return false;
        }
        if (head.data.getTicketId() == id) {
            head = head.next;
            return true;
        }
        Node current = head;
        while (current.next != null && current.next.data.getTicketId() != id) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
            return true;
        }
        return false;
    }

    // bılet nesnesı
    public Ticket findTicket(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getTicketId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // ekrana yazdır
    public void printList() {
        if (head == null) {
            System.out.println("No active ticket reservations.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // lıst to dızı
    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // sıralama algorıtmasına verı aktaema ıcın
    public Ticket[] toArray() {
        Ticket[] arr = new Ticket[size()];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }
}