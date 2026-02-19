 
import java.util.HashMap;

class Node{
    int data;
    Node next;
    Node(int d) {data = d; next = null; }
}

class Tortise_Hare {
    public int countNodesinLoop(Node head) {
        Node t=head,h=head;
        while(h!=null&&h.next!=null){
            t=t.next;
            h=h.next.next;
            if(h==t){
                int len=1;
                h=h.next;
                while(h!=t){
                len++;
                h=h.next;
                }return len;
            }
        }return 0;
    }
}



class hashing_technique {
    public int countNodesinLoop(Node head) {
        HashMap<Node,Integer>map=new HashMap<>();
       Node temp=head;
       int cnt=0;
       while(temp!=null){
           if(map.containsKey(temp))return cnt-map.get(temp)+1;
           cnt++;
           map.put(temp,cnt);
           temp=temp.next;
       }
       return 0;
    }
}