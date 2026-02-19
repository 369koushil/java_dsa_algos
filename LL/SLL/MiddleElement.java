 

class ListNode {
          int val;
          ListNode next;
          ListNode() {}
          ListNode(int val) { this.val = val; }
          ListNode(int val, ListNode next) { this.val = val; this.next = next; }
      }
class bruteForce {
    public ListNode middleNode(ListNode head) {
        int n=0;
        ListNode mover=head;
        while(mover!=null){
            n++;
            mover=mover.next;
        }
        int mNode=(n/2)+1;
        mover=head;
        while(mover!=null){
            mNode--;
            if(mNode==0)break;
            mover=mover.next;
        }

        return mover;
    }
}



class opitmal {
    public ListNode middleNode(ListNode head) {
        ListNode t=head;
        ListNode h=head;
        while(h!=null&&h.next!=null){
            t=t.next;
            h=h.next.next;
        }
    
        return t;
    }
}