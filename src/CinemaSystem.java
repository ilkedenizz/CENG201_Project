package cinema;

public class CinemaSystem {

    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;
    private int nextTicketId = 200;
    private int nextSeatNumber = 1;

    public CinemaSystem() {
        ticketList = new TicketList();
        seatQueue = new SeatQueue();
        cancellationStack = new CancellationStack();
    }

    public void addTicket(Ticket ticket) {
        ticketList.addTicket(ticket);
    }

    public void addSeatRequest(SeatRequest request) {
        seatQueue.enqueue(request);
    }
    public void addCancellationRecord(CancellationRecord record) {
        cancellationStack.push(record);
        ticketList.removeTicket(record.getTicketId());
    }

    public void processWaitingCustomer() {
        SeatRequest request = seatQueue.dequeue();

        if (request == null) {
            System.out.println("No waiting customers.");
            return;
        }

        Ticket ticket = new Ticket(nextTicketId,
                "Customer" + request.getCustomerId(),
                request.getMovieName(),
                "S" + nextSeatNumber, "19:00");

        ticketList.addTicket(ticket);
        nextTicketId++;
        nextSeatNumber++;

        System.out.println("Processed: " + ticket);
    }

    public void printSystemState() {
        System.out.println("Active Tickets:");
        ticketList.printList();

        System.out.println("Waiting Queue:");
        seatQueue.printQueue();

        System.out.println("Cancelled Tickets:");
        cancellationStack.printStack();
    }

    public void sortTicketsByShowTime() {
        Ticket[] arr = ticketList.toArray();

        for (int i = 1; i < arr.length; i++) {
            Ticket key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].getShowTime()
                    .compareTo(key.getShowTime()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
            
        }
    }
}
