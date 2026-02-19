

class Node{
    static Node head=null;
     int data;
     Node next;
     Node back;
     Node(int x){
        this.data=x;
     }
     Node(int x, Node back,Node next){
        this.data=x;
        this.back=back;
        this.next=next;
     }

     static Node deletion(Node head,int p){
         if(head==null)return null;
         int cnt=0;
         Node Knode=head;
        
         while(Knode!=null){
            cnt++;
            if(cnt==p){
                break;
            }
            Knode=Knode.next;
         }
         Node prev=Knode.back;
         Node front=Knode.next;

         if(prev==null&&front==null){
            return null;
         }
         else if(prev==null){
            return deleteHead(head);
         }
         else if(front==null){
            return deleteTail(head);
         }
         prev.next=front;
         front.back=prev;
         Knode.next=null;
         Knode.back=null;

         return head;
         
     }

     static Node deleteHead(Node head){
        if(head==null)return null;
        Node nextnode=head.next;
        nextnode.back=null;
        head.next=null;
        head=nextnode;
        return head;

     }

     static Node deleteTail(Node head){
        Node tail=head;
        while(tail.next!=null){
            tail=tail.next;
        }
        Node prevtail=tail.back;
        prevtail.next=null;
        tail.back=null;
        return head;
     }


 static Node creation(int x){
    Node newnode=new Node(x);
    if(head==null)head=newnode;
    else{
        Node prev=head;
        while(prev.next!=null){
           prev=prev.next;
        }
        prev.next=newnode;
        newnode.back=prev;
    }

    return head;
 }

static Node insertBeforeHead(Node head,int val){
    Node newnode=new Node(val);
    newnode.next=head;
    head.back=newnode;
    return newnode;
}

static Node insertBeforeTail(Node head,int val){
   
    Node mover=head;
    while(mover.next!=null){
    mover=mover.next;
    }
    Node prev=mover.back;
    Node  newnode=new Node(val,prev,mover);
    prev.next=newnode;
    mover.back=newnode;

    return head;
}
 static Node insertion(Node head,int p,int val){
    
    if(head==null)return new Node(val);

    Node Pnode=head;
    int cnt=0;
    while(Pnode!=null){
       cnt++;
       if(cnt==p){
        break;
       }Pnode=Pnode.next;
    }
    

    Node prev=Pnode.back;
    Node front=Pnode.next;
    if(prev==null){
        return insertBeforeHead(head, val);
    }else if(front==null){
        return insertBeforeTail(head, val);
    }
    Node newnode=new Node(val,prev,front);
    prev.next=newnode;
    front.back=newnode;

    return head;
 }

 static void printDDL(Node head){
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"--->");
        temp=temp.next;
    }System.out.println("null");
 }


 public DLLNode reverseDLL(DLLNode head) {
   if(head==null||head.next==null)return head;
   DLLNode mover=head,prevlast=null;
   while(mover!=null){
       DLLNode front=mover.next;
       mover.next=prevlast;
       mover.prev=front;
       prevlast=mover;
       mover=front;
   }
   return prevlast ;
}
    public static void main(random[] args) {
        int arr[]={1,2,3,4,5};
  for(int x:arr){
    creation(x);
  }
//   head=deletion(head,1);
//   head=insertBeforeHead(head, 56);
   head=insertion(head, 5, 100);
  printDDL(head);
    }
}



class DLLNode {
   int data;
   DLLNode next;
   DLLNode prev;

   DLLNode(int val) {
       data = val;
       next = null;
       prev = null;
   }
}