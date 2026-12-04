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
    dl.insertAtBegin(10);
    dl.insertAtBegin(20);
    dl.insertAtBegin(30);
    dl.insertAtBegin(40);
    dl.insertAtBegin(50);
    dl.printT2H();
}
}














