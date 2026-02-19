public class StackLL {
   private static class Node {
       int val;
       Node next;

       Node(int x) {
           this.val = x;
           this.next = null;
       }
   }

   private Node top = null;

   public int push(int x) {
       Node newNode = new Node(x);
       newNode.next = top;
       top = newNode;
       return top.val;
   }

   public int pop() {
       if (top == null) return -1;
       int x = top.val;
       top = top.next;
       return x;
   }

   public int top() {
       if (top == null) return -1;
       return top.val;
   }

   public static void main(String[] args) {
       StackLL stack = new StackLL();
       System.out.println(stack.push(2));
       System.out.println(stack.pop());  
       System.out.println(stack.pop()); 
       System.out.println(stack.pop()); 
       System.out.println(stack.push(4)); 
       System.out.println(stack.push(3));
       System.out.println(stack.push(7)); 
       System.out.println(stack.top());
   }
}



