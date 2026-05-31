class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class MergeList {

    public static Node merge(Node l1, Node l2) {

        if(l1 == null) return l2;
        if(l2 == null) return l1;

        Node ans = new Node(0);
        Node tail = ans;

        while(l1 != null && l2 != null) {

            if(l1.data <= l2.data) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }

            tail = tail.next;
        }

        if(l1 != null) tail.next = l1;
        if(l2 != null) tail.next = l2;

        return ans.next;
    }

    public static void print(Node head) {
        while(head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {

        Node head1 = new Node(1);
        head1.next = new Node(2);
        head1.next.next = new Node(4);

        Node head2 = new Node(1);
        head2.next = new Node(3);
        head2.next.next = new Node(4);

        Node head = merge(head1, head2);

        print(head);
    }
}