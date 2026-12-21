package cinema ;

public class TicketNode {
    Ticket data ;// stores the tıcket
    Ticket next ;
    
    public TicketNode(Ticket data ){
        this.data = data;
        this.next = null;
    }
}
