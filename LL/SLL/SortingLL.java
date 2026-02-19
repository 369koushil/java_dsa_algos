
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    ListNode midEle(ListNode head){
        ListNode t=head,h=head.next;
        while(h!=null&&h.next!=null){
            h=h.next.next;
            t=t.next;
        }
        return t;
    }
    public ListNode sortList(ListNode head) {
        if(head==null||head.next==null)return head;
        ListNode mid=midEle(head);
        ListNode left=head;
        ListNode right=mid.next;
        mid.next=null;
        left=sortList(left);
        right=sortList(right);
        
        return merge(left,right);
    }

    ListNode merge(ListNode left,ListNode right){
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        while(left!=null&&right!=null){
            if(left.val<=right.val){
               temp.next=left;
               left=left.next;
            }else{
                   temp.next=right;
                   right=right.next;
            }
            temp=temp.next;
        }
        
       if(left!=null)temp.next=left;
       if(right!=null)temp.next=right;

        return dummy.next;
    }
}