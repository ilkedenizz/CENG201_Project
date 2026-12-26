package cinema ;
public class CancellationRecord{ // stores ınfo 
    private int ticketId ;
    private String customerName ;
    private long cancellationTime ;
    
    public CancellationRecord ( int ticketId, String customerName, long cancellationTime){
        this.ticketId= ticketId ;
        this.customerName= customerName;
        this.cancellationTime= cancellationTime;
        
    }
    public int getTicketId (){ return ticketId ;}
    public String getCustomerName(){ return customerName;}
    public long  getCancellationTime() {return cancellationTime ;}
    
    public String toString(){
        return "Ticked ID : " + ticketId + " Customer : " + customerName+ " Cancel Time: " +cancellationTime ;
        
    
    }
}
