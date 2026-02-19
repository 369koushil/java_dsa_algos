 
import java.util.HashMap;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

 class using_hashing {
    public boolean hasCycle(ListNode head) {
        HashMap<ListNode,Integer>map=new HashMap<>();
        ListNode temp=head;
        while(temp!=null){
           if(map.containsKey(temp))return true;
            map.put(temp,1);
            temp=temp.next;
        }
        return false;
    }
}


 class Tortise_Hare {
    public boolean hasCycle(ListNode head) {
        ListNode t=head;
        ListNode h=head;
        while(h!=null&&h.next!=null){
          t=t.next;
          h=h.next.next;
          if(h==t)return true;
        }
        return false;
    }
}
