 
import java.util.HashMap;

import ListNode;;
///finding starting and end point

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

 class hashing_technique {
    public ListNode detectCycle(ListNode head) {
        HashMap<ListNode,Integer>map=new HashMap<>();
        ListNode mover=head;
        while(mover!=null){
            if(map.containsKey(mover))return mover; 
            map.put(mover,1);
            mover=mover.next;
        }
        return null;
    }
}


 class Tortise_Hare {
    public ListNode detectCycle(ListNode head) {
        ListNode h=head;
        ListNode t=head;
        while(h!=null&&h.next!=null){
        h=h.next.next;
        t=t.next;
        if(t==h){
            h=head;
            while(t!=h){
                t=t.next;
                h=h.next;
            }return h;
        }

        }return null;
    }
}