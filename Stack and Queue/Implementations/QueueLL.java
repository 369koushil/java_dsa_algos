public class QueueLL {
    private static class Node {
        int val;
        Node next;

        Node(int x) {
            this.val = x;
            this.next = null;
        }
    }

    private Node start = null;
    private Node end = null;

    public int push(int x) {
        Node newNode = new Node(x);
        if (start == null) {
            start = newNode;
            end = newNode;
        } else {
            end.next = newNode;
            end = newNode;
        }
        return end.val;
    }

    public int pop() {
        if (start == null) return -1;
        int ele = start.val;
        start = start.next;
        if (start == null) end = null;
        return ele;
    }

    public int top() {
        if (start == null) return -1;
        return start.val;
    }

    public static void main(String[] args) {
        QueueLL queue = new QueueLL();
        System.out.println(queue.pop());
        System.out.println(queue.push(9));
        System.out.println(queue.push(20));
        System.out.println(queue.pop());
        System.out.println(queue.pop());
        System.out.println(queue.pop());
    }
}
