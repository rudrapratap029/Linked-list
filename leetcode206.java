
// reverse a linked list

public class leetcode206 {
  public ListNode reverseList(ListNode head) {
 Node prev = null;
    Node curr = head;
      Node frwd = null;
while(curr != null){
     frwd = curr.next;
      curr.next = prev;
      prev = curr;
      curr = frwd;

}
   
 }

  return prev;
}
