
class Node {
  int val;
  Node next;

  Node(int val) {
    this.val = val;
  }
}

public class display_all_node {

  public static void display(Node head) {

    Node temp = head;
    while (temp != null) {
      System.out.println(temp.val + " ");
      temp = temp.next;
    }

    System.out.println();
  }

  public static void main(String args[]) {
    Node a = new Node(50);
    Node b = new Node(30);
    Node c = new Node(24);
    Node d = new Node(74);
    Node e = new Node(98);
    Node f = new Node(02);
    Node g = new Node(65);

    a.next = b;
    b.next = c;
    c.next = d;
    d.next = e;
    e.next = f;
    f.next = g;
    display(a);
  }

}
