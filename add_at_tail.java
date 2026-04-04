
class Node {
  int val;
  Node next;

  Node(int val) {
    this.val = val;
  }
}

class LinkedList {
   Node head ;
 Node tail;

 int size ;
void addAtTail(int val) {

  Node temp = new Node(val);
  if (tail == null) head  = tail = temp ;
  else{
    tail.next = temp ;
         tail = temp  ;
  }
   size++;
}
   void display(){
    if(head == null) return ;
     Node temp = head ;
     while(temp  != null){

      System.out.println(temp.val + " ");
      temp = temp.next;
     }
     System.out.println();
   }

}

public class add_at_tail {

  public static void main(String[] args) {
    LinkedList ll = new LinkedList();

    // creating the nodes

    Node a = new Node(21);
    Node b = new Node(55);
    Node c = new Node(25);
    Node d = new Node(02);

    // connecting the nodes
    a.next = b;
    b.next = c;
    c.next = d;
     //  ADD THESE LINES (ATTACH)     
    ll.head = a ;
    ll.tail = d;
   
    // now add at tail
    ll.addAtTail(54);
    ll.display(); 

  }

}
