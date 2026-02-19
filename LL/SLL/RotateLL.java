 
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null)return head;
        ListNode tail=head;
        int len=1;
        while(tail.next!=null){
            len++;
            tail=tail.next;
        }
        if(k%len==0)return head;

        tail.next=head;
        int cnt=0;
        len=len-k%len;
        ListNode mover=null;
        tail=head;
        while(tail!=null){
            cnt++;
            if(cnt==len){
                mover=tail.next;
                tail.next=null;
                break;
            }tail=tail.next;
        }return mover;
    }
}