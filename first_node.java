
class Node {
  int val;
  Node next;
}

public class first_node {
  public static void main(String[] args) {

    // Creating our Nodes
    Node a = new Node();
    a.val = 10;
    Node b = new Node();
    b.val = 20;
    Node c = new Node();
    c.val = 30;
    Node d = new Node();
    d.val = 40;
    // connecting our nodes
    a.next = b;
    b.next = c;

    
    c.next = d;
    System.out.println(a.val);

    System.out.println(a);
    System.out.println(a.next);
    System.out.println(a.next.next.val);

  }
}


//        Creating by using constructer
class Node {
  Node next;
  int val;

  Node(int val) {
    this.val = val;
  }
}

public class first_node  {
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

    System.out.println(a.next.val);
  }

}

 
 
