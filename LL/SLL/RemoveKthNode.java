 
//removing kth node from end of the LL

class bruteForce {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null||head.next==null){
            return null;
        }
        ListNode mover=head;
        int cnt=0;
        while(mover!=null){
            cnt++;
            mover=mover.next;
        }
        cnt=cnt-n;
        if(cnt==0)return head.next;
        mover=head;
        while(mover!=null){
            cnt--;
            if(cnt==0){
                mover.next=mover.next.next;
                break;
            }mover=mover.next;
        }
        return head;
    }
}