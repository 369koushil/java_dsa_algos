 
import java.util.Stack;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    ListNode reverseLL(ListNode head){
         ListNode prev=null,temp=head;
         while(temp!=null){
             ListNode front=temp.next;
             temp.next=prev;
             prev=temp;
             temp=front;
         }
         return prev;
     }
     public boolean isPalindrome(ListNode head) {
         if(head==null||head.next==null)return true;
         ListNode t=head,h=head;
         while(h.next!=null&&h.next.next!=null){
             t=t.next;
             h=h.next.next;
         }
         ListNode first=head;
         ListNode second=reverseLL(t.next);
         while(second!=null){
             if(first.val!=second.val)return false;
             first=first.next;
             second=second.next;
         }
         return true;
     }
 }



 class usingStack {
    public boolean isPalindrome(ListNode head) {
        Stack<Integer>stack=new Stack<>();
        ListNode mover=head;
        while(mover!=null){
            stack.push(mover.val);
            mover=mover.next;
        }
        mover=head;
        while(mover!=null){
          if(stack.pop()!=mover.val)return false;
          mover=mover.next;
        }
        return true;
    }
}