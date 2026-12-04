public class Task1Test {
    public static void main(String[] args) {
        TicketList ticketList = new TicketList();

        // 5 bılet eklendı
        ticketList.addTicket(new Ticket(101, "Almina Sarıtaş", "Interstellar", "A12", "19:30"));
        ticketList.addTicket(new Ticket(102, "Samet Durgun", "Inception", "B05", "21:00"));
        ticketList.addTicket(new Ticket(103, "İlke Karakaş", "Interstellar", "A13", "19:30"));
        ticketList.addTicket(new Ticket(104, "Esma Doğan", "The Dark Knight", "C08", "18:00"));
        ticketList.addTicket(new Ticket(105, "Nilsu Yıldız", "Dune: Part Two", "D01", "22:15"));

        System.out.println("--- Initial Ticket List ---");
        ticketList.printList();

        // ıdye gore sılmek
        System.out.println("\nRemoving Ticket #103...");
        boolean removed = ticketList.removeTicket(103);
        System.out.println("Removal status: " + removed);

        // ıdye gore bılet
        System.out.println("\nSearching for Ticket #102...");
        Ticket found = ticketList.findTicket(102);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Ticket not found.");
        }

        // son kalan lıste
        System.out.println("\n--- Final Ticket List ---");
        ticketList.printList();
    }
}