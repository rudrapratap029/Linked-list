import java.util.*;

class Node {
  Node next;
  int val;

  Node(int val) {
    this.val = val;
  }
}

public class second_node {
  public static void main(String args[]) {
    // Creating and Passing the value in the Node

    Node a = new Node(10);
    Node b = new Node(20);
    Node c = new Node(30);
    Node d = new Node(40);

    // Coonecting Node
    a.next = b;
    b.next = c;
    c.next = d;

    System.out.println(a.next.next.val);
  }

}
