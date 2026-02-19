import java.util.*;
class MyStack { 
    Queue<Integer> que;

  public MyStack() {
      this.que=new LinkedList<Integer>();
  }
  
   public void push(int x) 
  {
     que.add(x);
     for(int i=0;i<que.size()-1;i++)
     {
         que.add(que.poll());
     }
  }
  
  public int pop() {
      return que.poll();
  }
  
  public int top() {
      return que.peek();
  }
  
  public boolean empty() {
      return que.isEmpty();
  }
}



