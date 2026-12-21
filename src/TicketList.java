package cinema ;

public class TicketList {

    private TicketNode head ;
    private TicketNode tail;
    private int size;
    public TicketList(){
        head= null ;
        tail= null ;
        size= 0 ;

    }
    public void addTicket(Ticket t){
        TicketNode newNode= new TicketNode(t);

        if (head== null){
            head = newNode ;
            tail= newNode ;

        }else {
            tail.next= newNode;
            tail= newNode;
        }
        size++;
    }
    public boolean removeTicket(int id){
        if(head==null){
            return false;

        }
        if (head.data.getTicketId()== id){
            head= head.next;

            if (head==null){
                tail=null ;

            }
            size-- ;
            return true ;


        }
        TicketNode prev= head;
        TicketNode temp= head.next;

        while (temp !=null){
            if (temp.data.getTicketId()== id){
                prev.next = temp.next;

                if (temp==tail){
                    tail=prev;

                }
                size-- ;
                return true ;
            }
            prev= temp;
            temp= temp.next;

        }
        return false ;

        
    }
    public Ticket findTicket(int id){
        TicketNode temp =head;
        
        while (temp != null){
            if (temp.data.getTicketId()==id){
                return temp.data;
                
            }
            temp=temp.next;
            
        }
        return null;
        
    }
    public int getSize(){  //return list size
        return size ;
        
    }
    public Ticket [ ] toArray(){
        Ticket[] arr = new Ticket [size];
        TicketNode temp= head;
        int i =0 ;
        
        while(temp!=null){
            arr[i]=temp.data ;
            i++ ;
            temp= temp.next ;
            
        }
        return arr ;
        
    }
    public void printList(){
        TicketNode temp= head;
        
        while(temp!=null){
            System.out.println(temp.data);
            temp = temp.next ;
            
        }
    }
}
