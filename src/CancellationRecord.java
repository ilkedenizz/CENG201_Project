package cinema ;
public class CancellationRecord{
    private int tickedId ;
    private String customerName ;
    private long cancellationTime ;
    
    public CancellationRecord ( int tickedId, String customerName, long cancellationTime){
        this.tickedId= tickedId ;
        this.customerName= customerName;
        this.cancellationTime= cancellationTime;
        
    }
    public int getTickedId (){ return tickedId ;}
    public String getCustomerName(){ return customerName;}
    public long  getCancellationTime() {return cancellationTime ;}
    
    public String toString(){
        return "Ticked ID : " + tickedId + " Customer : " + customerName+ " Cancel Time: " +cancellationTime ;
        
        
    }
}
