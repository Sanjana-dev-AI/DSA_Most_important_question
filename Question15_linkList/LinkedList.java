public class LinkedList {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head;
    static Node tail;
    static int size = 0;

    public static void firstAdd(LinkedList list, int data) {
        Node newnode = new Node(data);

        if (head == null && tail == null) {
            head = tail = newnode;
            size++;
            return;
        }

        newnode.next = head;
        head = newnode;
        size++;
    }

    public static void lastAdd(LinkedList list, int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }

        tail.next = newNode;
        tail = newNode;
        size++;
    }

    public static void addMidd(int data, int index) {
        Node newNode = new Node(data);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }

        Node temp = head;
        int i = 0;

        while (i < index - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    public static void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static int remove() {

        if (size == 0) {
            System.out.println("LinkedList is empty");
            return -1;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        Node prev = head;

        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;

        return val;
    }
    public static int removefirst(){
      if(size==0){
        System.out.println("LinkedList is empty");
        return -1;
      }
      else if(size==1){
        int val = head.data;
        head=tail=null;
        size=0;
        return val;
      }
      int val = head.data;
      head = head.next;
      size--;
      return val;

    }
public static int search(int key){
  Node temp=head;
  int count=-1;
  while(temp!=null){
    count=count+1;
    if(temp.data==key){
      break;
    }
  temp=temp.next;
  if(temp==null){
    return -1;
  }
  }
  return count;
}
    public static void main(String args[]) {

        LinkedList l = new LinkedList();

        firstAdd(l, 10);
        firstAdd(l, 20);
        firstAdd(l, 30);
        firstAdd(l, 40);
        firstAdd(l, 50);
        firstAdd(l, 60);
        firstAdd(l, 70);

        printList();

        System.out.println();

        lastAdd(l, 10);
        lastAdd(l, 20);
        lastAdd(l, 30);
        lastAdd(l, 40);
        lastAdd(l, 50);

        printList();

        System.out.println();

        addMidd(9, 2);

        printList();

        System.out.println();

        System.out.println("Removed: " + remove());

        printList();
        removefirst();
        printList();
        int res=search(10);
        System.out.println(res);
    }
}