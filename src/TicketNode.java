package cinema ;

public class TicketNode {
    Ticket data ;// stores the tıcket
    TicketaNode next ;
    
    public TicketNode(Ticket data ){
        this.data = data;
        this.next = null;
    }
}
