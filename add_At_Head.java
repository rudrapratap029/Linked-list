
class Node {
  int val;
  Node next;

  Node(int val) {
    this.val = val;
  }
}

class LinkedList {

  Node head;
  Node tail;
  int size;

  void addAtHead(int val) {
    Node temp = new Node(val);
    if (head == null)
      head = tail = temp;
    else {
      temp.next = head;
      head = temp;

    }
    size++;
  }

  void display() {
    if (head == null)
      return;
    Node temp = head;
    while (temp != null) {
      System.out.println(temp.val + " ");
      temp = temp.next;

    }
    System.out.println();

  }
}

public class add_At_Head {

  public static void main(String[] args) {
    LinkedList ll = new LinkedList();
    Node a = new Node(52);
    Node b = new Node(54);
    Node c = new Node(64);
    Node d = new Node(95);

    //  define head and tail 
    ll.head = a;
    ll.tail = d;
    //  connecting the nodes 
    a.next = b;
    b.next = c;
    c.next = d;

    ll.addAtHead(07);
    ll.display();
  }

}
