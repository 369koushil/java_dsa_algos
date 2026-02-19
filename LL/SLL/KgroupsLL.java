import ListNode;

 
class Solution {
    ListNode reverse(ListNode head){
        ListNode mover=head,prev=null;
        while(mover!=null){
            ListNode front=mover.next;
            mover.next=prev;
            prev=mover;
            mover=front;
        }
        return prev;
    }


    ListNode getKthNode(ListNode temp,int g){
        int k=0;
        while(temp!=null){
            k++;
            if(k==g)return temp;
          
             temp=temp.next;
        }return null;
    }





    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prevLast = null;
        while (temp != null) {
            ListNode kThNode = getKthNode(temp, k);
            if (kThNode == null) {
                if (prevLast != null) {
                    prevLast.next = temp;
                }
                break;
            }
            ListNode nextNode = kThNode.next;
            kThNode.next = null;
            reverse(temp);
            if (temp == head) {
                head = kThNode;
            } else {
                prevLast.next = kThNode;
            }
            prevLast = temp;
            temp = nextNode;
        }
        return head;
    }
    }