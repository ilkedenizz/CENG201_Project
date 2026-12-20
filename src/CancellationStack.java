package cinema ;

public class CancellationStack {
    private CancellationNode top ;  //most recent cancellation on top
    private int count ;// number of items in the stack

    public CancellationStack () {
        top= null
                ;
        count = 0;

    }

    //puts a new cancellation record on top of the stack
    public void push(CancellationRecord record) {
        CancellationNode newNode = new CancellationNode(record ) ;
        newNode.next= top ;
        top= newNode ;
        count = count + 1 ;

    }
    public Cancellationrecord pop(){
        if (top== null){
            return null ; //stack is empty
            
        }
        CancellationRecord removed = top.data ; //save top item
        top = top.next;
        count = count -1 ;
        return removed;
        
    }
    public CancellationRecord peek (){
        if (top == null ) {
            return null ;
            
        }
        public int size (){ return count ;}
        
            
        public void printStack(){ 
            if (top== null ){
                System.out.println (" Stack is empty. ") ;
                return ;
                
            }
            CancellationNode temp= top ;
            while (temp != null) {
                System.out.println(" "+ temp.data);
                temp = temp.next;
                        
            }
    }

}
