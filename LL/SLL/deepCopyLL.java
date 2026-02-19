import java.util.HashMap;
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node>map=new HashMap<>();
        Node temp=head;
        while(temp!=null){
            map.put(temp,new Node(temp.val));
         temp=temp.next;
        }
        temp=head;
        while(temp!=null){
            Node copy=map.get(temp);
            copy.next=map.get(temp.next);
            copy.random=map.get(temp.random);
            temp=temp.next;
        }

        return map.get(head);

    }
}



class optimial_approach {
    public Node copyRandomList(Node head) {
        Node temp=head;
        while(temp!=null){
            Node newnode=new Node(temp.val);
            newnode.next=temp.next;
            temp.next=newnode;
            temp=temp.next.next;
        }
            temp=head;

            while(temp!=null){
                Node copy=temp.next;
                if(temp.random!=null){
                copy.random=temp.random.next;
                }else{
                    copy.random=null;
                }
                temp=temp.next.next;
            }

            Node dummy=new Node(-1);
            Node res=dummy;
            temp=head;
            while(temp!=null){
                res.next=temp.next;
                res=res.next;
                temp.next=temp.next.next;
                temp=temp.next;
            }
            return dummy.next;
        }
    
}