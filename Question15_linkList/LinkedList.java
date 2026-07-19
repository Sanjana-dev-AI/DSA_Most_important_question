public class LinkedList{
  public static class Node{
    int data;
    Node next;
    public Node(int data){
      this.data=data;
      this.next=null;
    }

  }
      static Node head;
    static Node tail;
  public static void firstAdd(LinkedList list,int data){
    // create node;
   Node newnode=new Node(data);
    if(head == null && tail == null){
       head=tail=newnode;

       return;
    }
    // node node
    newnode.next=head;

    // assigned head into new node
    head=newnode;

  }
  public static void lastAdd(LinkedList list,int data){
    int size=0;
    // base case
     Node newNode=new Node(data);
     size++;
     System.out.println(size);
    if(head==null){
      head=tail=newNode;
      return;
    }
   
    tail.next=newNode;
    tail=newNode;
  }
  public static void addMidd(int data,int index){
    Node newNode=new Node(data);

    if (index == 0) {
        newNode.next = head;
        head = newNode;
        return;
    }
    Node temp=head;
    int i=0;
    while(i<index-1){
      temp=temp.next;
      i++;

    }
    newNode.next=temp.next;
   temp.next=newNode;

  }
  //printlinkedlist
      public static void printList() {
        Node temp = head; 

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
    public static remove(){
      if(size==0){
        System.out.println("linkelist is empty");
        else if(size==1){
          int val=head.data;
          head=tail=null;
         size=0;return value;
        }
        // prev->  i=size-2;
        Node prev=head;
        for(int i=0;i<size-2;i++){
          prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;

        return val;

      }
    }
  public static void main(String args[]){
    LinkedList l=new LinkedList();
    firstAdd(l,10);
    firstAdd(l,20);
    firstAdd(l,30);
    firstAdd(l,40);
    firstAdd(l,50);
    printList();
  System.out.println();
   lastAdd(l,10);
   lastAdd(l,20);
   lastAdd(l,30);
   lastAdd(l,40);
  lastAdd(l,50);
   printList();
   System.out.println();
   addMidd(9,2);
   printList();


  }
}