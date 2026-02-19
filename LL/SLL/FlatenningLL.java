 import java.util.*;

 class Node
{
    int data;
    Node next;
    Node bottom;
    Node(int data)
    {
        this.data = data;
        next = null;
    }
}
class Solution {
    // Function to flatten a linked list
    Node flatten(Node root) {
        ArrayList<Integer>arr=new ArrayList<>();
        Node temp=root;
        while(temp!=null){
            arr.add(temp.data);
            Node t=temp.bottom;
            while(t!=null){
                 arr.add(t.data);
                t=t.bottom;
            }
            temp=temp.next;
        }
        
        Collections.sort(arr);
        Node newnode=new Node(arr.get(0));
        Node mover=newnode;
        for(int i=1;i<arr.size();i++){
            mover.bottom=new Node(arr.get(i));
            mover=mover.bottom;
        }
        return newnode;
    }
}





class optimized_approach {
    // Function to merge two sorted linked lists
    Node merge(Node l1, Node l2) {
        Node dummy = new Node(-1); // Dummy node for the merged list
        Node temp = dummy;

        // Merge the two lists
        while (l1 != null && l2 != null) {
            if (l1.data < l2.data) {
                temp.bottom = l1;
                l1 = l1.bottom;
            } else {
                temp.bottom = l2;
                l2 = l2.bottom;
            }
            temp = temp.bottom;
        }

        // Attach the remaining nodes, if any
        if (l1 != null) temp.bottom = l1;
        if (l2 != null) temp.bottom = l2;

        return dummy.bottom; // Return the merged list starting from the first real node
    }

    // Function to flatten the linked list
    Node flatten(Node root) {
        if (root == null || root.next == null) return root;

        // Recursively flatten the next list
        Node flattenedNext = flatten(root.next);

        // Merge the current list with the flattened next list
        return merge(root, flattenedNext);
    }
} 