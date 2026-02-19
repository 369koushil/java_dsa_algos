class Node
{
    int data;
    Node next;
    Node(int data)
    {
        this.data = data;
        next = null;
    }
}

class Solution {
    static Node segregate(Node head) {
        Node zero=new Node(-1);
        Node zerotemp=zero;
        Node one=new Node(-1);
        Node onetemp=one;
        Node two=new Node(-1);
        Node twotemp=two;
        
        Node temp=head;
        while(temp!=null){
            if(temp.data==0){
                zerotemp.next=temp;
                zerotemp=zerotemp.next;
            }else if(temp.data==1){
                onetemp.next=temp;
                onetemp=onetemp.next;
            }else{
                twotemp.next=temp;
                twotemp=twotemp.next;
            }temp=temp.next;
        }
        
        zerotemp.next = (one.next != null) ? one.next : two.next;
        onetemp.next=two.next;
        twotemp.next=null;
        return zero.next;
    }
}



class BruteForce {
    // Function to sort a linked list of 0s, 1s and 2s.
    static Node segregate(Node head) {
        Node mover=head;
       int zeroes=0,ones=0,twos=0;
       while(mover!=null){
           if(mover.data==0)zeroes++;
           else if(mover.data==1)ones++;
           else twos++;
           mover=mover.next;
       }
       mover=head;
       while(mover!=null){
           if(zeroes!=0){mover.data=0;zeroes--;}
           else if(ones!=0){mover.data=1;ones--;}
           else {mover.data=2;twos--;}
           mover=mover.next;
       }
       return head;
    }
}