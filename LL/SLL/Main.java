public class Main{
    static Node head=null;
     static class Node{
         int data;
         Node next;
         Node(int x){
             this.data=x;
         }
     }
     
     static void insert(int x){
         Node curr=new Node(x);
         if(head==null){head=curr;
         return;}
          Node mover=head;
         while(mover.next!=null)mover=mover.next;
         mover.next=curr;
     }
     
     static void printll(){
         if(head==null){
         System.out.print("empty cannot print ");
         return;
         }
          Node curr=head;
            while(curr!=null){
             System.out.print(curr.data+"--->");
             curr=curr.next;
            }
            System.out.print("null");
          
     }
     
     static Node delete(Node head,int p){
         Node mover=head;
          if(head==null || head.next==null){
             System.out.println("null cannot delete");
             return head;
         }
         if(p==1){
             mover=head.next;
             head=mover;
             return head;
         }
        
         int cnt=0;
         Node prev=null;
         while(mover.next!=null){
             cnt++;
             if(cnt==p){
                 prev.next=prev.next.next;
                 break;
             }
             prev=mover;
             mover=mover.next;
         }
         return head;
     }

     static Node deleteval(Node head,int val){
        Node mover=head;
         if(head==null){
            System.out.println("null cannot delete");
            return head;
        }
        if(head.data==val){
            head=head.next;
            return head;
        }
       
        Node prev=null;
        while(mover.next!=null){
            if(mover.data==val){
                prev.next=prev.next.next;
                return head;
            }
            prev=mover;
            mover=mover.next;
        }
        System.out.print("element is not there");
        return head;
    }
     
    static  Node insert(Node head,int p,int val){
        Node newnode=new Node(val);
         if(head==null){
            if(p==1){
                head=newnode;
                return head;
            }else{
                return null;
            }
        }
        if(p==1){
            newnode.next=head;
            head =newnode;
        };

        
        int cnt=0;
         Node mover=head;
        while(mover!=null){
            cnt++;
            if(cnt==p-1){
                newnode.next=mover.next;
                mover.next=newnode;
                break;
            }
            mover=mover.next;
        }
         return head;

    }
     
     public static void main(String []args){
         int arr[]={2,4,3};
         for(int i=0;i<arr.length;i++){
             insert(arr[i]);
         }
       
        // delete(head,3);
        // deleteval(head, 3);
        head=insert(head,4,12);
         printll();
         
         
     }
 }