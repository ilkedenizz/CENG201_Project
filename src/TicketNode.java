package cinema ;

public class TicketNode {
    Ticket data ;// stores the tıcket
    TicketNode next ;
    
    public TicketNode(Ticket data ){
        this.data = data;
        this.next = null;
    }
}
