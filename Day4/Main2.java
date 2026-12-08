class DoublyLinkedList{
    class node{
        int data;
        node next;
        node prev;
        node(int data){
            this.data = data;
            this.next =null;
            this.prev = null;
        }
    }node head;node tail;

    public void insertAtBegin(int data){
        node newnode = new node(data);
        if(head== null){
            head = tail = newnode;return ;
        }
        newnode.next = head;
        head.prev = newnode;
        head = newnode;
    }

    public void insertAtEnd(int data){
        node newnode = new node(data);
        if(head == null){
            head = tail = newnode; return ;
        }
        node temphead = head;
        while (temphead.next!=null) {
            temphead = temphead.next;
        }temphead.next = newnode;
        newnode.prev = temphead;
        tail = newnode;
    }
    public void deleteAtBegin(){
        head=head.next;
        head.prev = null;
    }

    public void deleteAtEnd(){
        if (head==null || tail== null) return ;

        if(head.next == null){
            head = tail= null;return;
        }
        node temphead = head;
        while (temphead.next.next != null) {
            temphead = temphead.next;
        }
        temphead.next = null;
        tail = tail.prev;
    }
    
    public void printH2T(){
        node temphead = head;
        while (temphead != null) {
            System.err.print(temphead.data+" ");
            temphead = temphead.next;
        }
    }
    public void printT2H(){
        node temptail = tail;
        while (temptail != null) {
            System.err.print(temptail.data+" ");
            temptail = temptail.prev;
        }
    }

}
public class Main2 {
public static void main(String[] args) {
    DoublyLinkedList dl = new DoublyLinkedList();
    dl.insertAtEnd(10);
   dl.deleteAtEnd();
   dl.printH2T();
   System.out.println();
   dl.printT2H();
}
}














