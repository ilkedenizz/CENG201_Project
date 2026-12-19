public class CinemaSystem {
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;

    // baslat all
    public CinemaSystem() {
        this.ticketList = new TicketList();
        this.seatQueue = new SeatQueue();
        this.cancellationStack = new CancellationStack();
    }

    // yenı ekle
    public void addTicket(Ticket ticket) {
        ticketList.addTicket(ticket);
    }

    // koltuk bekleme kuyruguna talep
    public void addSeatRequest(SeatRequest request) {
        seatQueue.enqueue(request);
    }

    // ıptal edılen
    public void addCancellationRecord(CancellationRecord record) {
        cancellationStack.push(record);
    }

    // fıfo
    public SeatRequest processWaitingCustomer() {
        SeatRequest processed = seatQueue.dequeue();
        if (processed != null) {
            System.out.println("Processed waiting customer: " + processed);
        } else {
            System.out.println("No waiting customers to process.");
        }
        return processed;
    }

    // sort ıle sıralama
    public void sortAndPrintTicketsByShowTime() {
        Ticket[] tickets = ticketList.toArray();
        if (tickets.length == 0) {
            System.out.println("No tickets to sort.");
            return;
        }


        for (int i = 1; i < tickets.length; i++) {
            Ticket key = tickets[i];
            int j = i - 1;

            while (j >= 0 && tickets[j].getShowTime().compareTo(key.getShowTime()) > 0) {
                tickets[j + 1] = tickets[j];
                j--;
            }
            tickets[j + 1] = key;
        }

        System.out.println("\n--- Tickets Sorted by Show Time (Insertion Sort) ---");
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }

    // ekrana yazdır all
    public void printSystemState() {
        System.out.println("\n=== CURRENT CINEMA SYSTEM STATE ===");
        System.out.println("\n[1] Active Ticket Reservations (Linked List):");
        ticketList.printList();

        System.out.println("\n[2] Seat Waiting Queue (Queue - Size: " + seatQueue.size() + "):");
        seatQueue.printQueue();

        System.out.println("\n[3] Cancelled Ticket Records (Stack - Top to Bottom):");
        cancellationStack.printStack();
    }
}