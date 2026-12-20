package cinema;

// node for lınkedlıst
public class CancellationNode{
    CancellationRecord data;
    CancellationNode next;

    public CancellationNode(CancellationRecord data) {
        this.data= data ; 
        this.next = null;
    }
}
