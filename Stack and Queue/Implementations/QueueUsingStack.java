import java.util.*;
class MyQueue {
    Stack<Integer>s1;
    Stack<Integer>s2;
   public MyQueue() {
       this.s1=new Stack<Integer>();
       this.s2=new Stack<Integer>();
   }
   
   public void push(int x) {
       s1.add(x);
   }
    
   public int pop() {
       if(s2.isEmpty()){
           int size=s1.size();
           for(int i=0;i<size;i++){
               s2.add(s1.pop());
           }
           return s2.pop();
       }
       return s2.pop();
   }
   
   public int peek() {
       if(s2.isEmpty()){
           int size=s1.size();
           for(int i=0;i<size;i++){
               s2.add(s1.pop());
           }
           return s2.peek();
       }
       return s2.peek();
   }
   
   public boolean empty() {
       if(s2.empty()){
         return s1.empty();
       }
       return s2.empty();
   }
 }