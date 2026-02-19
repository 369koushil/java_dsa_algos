 
class using_recursion {
    
    int helper(Node temp){
       if(temp==null)return 1;
       int carry=helper(temp.next);
      if(temp.data+carry>=10){
          temp.data=0;
          return 1;
      }
      temp.data+=carry;
      return 0;
       
    }
    public Node addOne(Node head) {
    if (head == null) return new Node(1);
      int carry=helper(head);
       if(carry==1){
           Node newnode=new Node(1);
           newnode.next=head;
           return newnode;
       }
           return head;
      
    }
}




class using_reverse_bruteforce {
    Node reverse(Node head){
       if(head==null||head.next==null)return head;
       Node prev=null,mover=head;
       while(mover!=null){
           Node front=mover.next;
           mover.next=prev;
           prev=mover;
           mover=front;
       }return prev;
   }
   public Node addOne(Node head) {
      head=reverse(head);
      Node mover=head;
      int carry=1;
      while(mover!=null){
          mover.data+=carry;
          if(mover.data>=10){
              carry=1;
              mover.data=0;
          }else{
              carry=0;
              break;
          }
          mover=mover.next;
      }
      head=reverse(head);
      if(carry==1){
          Node newnode=new Node(1);
          newnode.next=head;
          return newnode;
      }return head;
   }
}