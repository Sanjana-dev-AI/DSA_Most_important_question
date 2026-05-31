public class Intersection {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    static Node intersection(Node l1, Node l2) {

        if(l1 == null || l2 == null) return null;

        Node p1 = l1;
        Node p2 = l2;

        while(p1 != p2) {

            p1 = (p1 == null) ? l2 : p1.next;
            p2 = (p2 == null) ? l1 : p2.next;
        }

        return p1;
    }

    public static void main(String[] args) {

       Node l1 = new Node(1);
        l1.next = new Node(2);
        l1.next.next = new Node(3);

       Node l2 = new Node(3);
        l2.next = new Node(4);
        l2.next.next = new Node(5);
        l2.next.next.next = l1.next.next;

        Node result = intersection(l1, l2);

        if(result != null)
            System.out.println("Intersection at: " + result.val);
        else
            System.out.println("No Intersection");
    }
}