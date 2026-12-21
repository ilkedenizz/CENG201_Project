package cinema ;

public class Ticket {
    private int ticketId;
    private String customerName;
    private String movieName ;
    private String seatNumber;
    private String showTime ;
    public Ticket (int ticketId, String customerName, String movieName, String seatNumber, String showTime){

        this.ticketId= ticketId;
        this.customerName= customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime= showTime;


    }
    public int getTicketId() { return ticketId;}
    public String getCustomerName (){ return customerName; }
    public String getMovieName (){ return movieName;}
    public String getSeatNumber(){ return seatNumber;}
    public String getShowTime(){ return showTime;}
    public String toString(){   // turns the tıcket ınto a text
        return "ID : "+ ticketId + ", Name : "+customerName +" Movie: "+ movieName + "Seat : "+ seatNumber + "Time : "+ showTime ;

    }





}
