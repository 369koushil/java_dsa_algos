import java.util.Stack;

//using LL


class MinStack {
    Node head;
    class Node{
        int val,min=Integer.MAX_VALUE;
        Node next;
        Node(int val,int min){
            this.val=val;
            this.min=min;
        }
    }
    public MinStack() {
        this.head=null;
    }
    
    public void push(int val) {
        if(head==null){
            head=new Node(val,val);
        }else if(val<head.min){
            Node curr=new Node(val,val);
            curr.next=head;
            head=curr;
        }else{
            Node curr=new Node(val,head.min);
            curr.next=head;
            head=curr;
        }
    }
    
    public void pop() {
        head=head.next;
    }
    
    public int top() {
        return head.val;
    }
    
    public int getMin() {
        return head.min;
    }
}

//-------------------------------------------------------------------------------------------------------------//

class MinStack_brute_force {
    Stack<Node>s;
    class Node{
        int val;
        int min;
        Node(int val,int min){
            this.val=val;
            this.min=min;
        }
    }
    public MinStack_brute_force() {
        this.s=new Stack<>();
    }
    
    public void push(int val) {
        if(s.empty()){

            s.push(new Node(val,val));
        }
        else if(val<s.peek().min){
            s.push(new Node(val,val));
        }else{
            s.push(new Node(val,s.peek().min));
        }
    }
    
    public void pop() {
        s.pop();
    }
    
    public int top() {
        return s.peek().val;
    }
    
    public int getMin() {
        return s.peek().min;
    }
}

//-------------------------------------------------------------------------------------------------------------//

class MinStack {

    private Stack<Long> s; 
    private long min;

    public MinStack() {
        this.s = new Stack<>();
        this.min = Long.MAX_VALUE; 
    }
    
    public void push(int val) {
        long value = (long) val; 
        if (s.isEmpty()) {
            min = value;         
            s.push(value);       
        } else if (value < min) {
            s.push(2 * value - min); 
            min = value;            
        } else {
            s.push(value);        
        }
    }
    
    public void pop() {
        
        long top = s.pop();
        if (top < min) {             
            min = 2 * min - top;     
        }
    }
    
    public int top() {
        
        long top = s.peek();
        if (top < min) {
            return (int) min;        
        }
        return (int) top;            
    }
    
    public int getMin() {
       
        return (int) min; 
    }
}
