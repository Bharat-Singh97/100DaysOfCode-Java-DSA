public class Solution {
    public boolean hasCycle(ListNode head) {

        // Both pointers start from head
        ListNode slow = head;
        ListNode fast = head;

         // Check whether fast can move two steps and cycle list me last null nahi or uske fast pos = 1 ko point karega last ke bad ye jaruri nahi ki start hi kare
        while (fast != null && fast.next != null) {
                        
            // Move one step
            slow = slow.next;

             // Move two steps
            fast = fast.next.next;

            // Check whether both refer to same node
            if(slow == fast ){
                return true;
            }
        }
        
      // No cycle found
        return false;
    }
}
