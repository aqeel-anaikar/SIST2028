class Stackk{
    int limit;
    static int cnt = 0;
    Stackk(int limit){
        this.limit = limit;
    }
    class node{
        int data;
        node next;
        node(int data){
            this.data = data;
            this.next =null;
        }
    }node top;
    public void push(int data){
        if(cnt>=limit) return ;
        cnt++;
        node newnode = new node(data);
        newnode.next = top;
        top= newnode;
    }
    public boolean isFull(){
        return cnt==limit;
    }
    public void pop(){
        if(top == null) return ;
        top = top.next;
    }
    public int peek(){
        return top.data;
    }
    public boolean isEmpty(){
        return top==null;
    }
    public  void printStack(){
        node temptop = top;
        while (temptop != null) {
            System.out.println(temptop.data);
            temptop = temptop.next;
        }
    }  
}
public class Main {
    public static void main(String[] args) {
        Stackk stack = new Stackk(10);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("The peek is :"+stack.peek());
        System.out.println("Is Stack Empty :"+stack.isEmpty());
        System.out.println("Is Stack Full :"+stack.isFull());
        stack.printStack();
    }    
}
