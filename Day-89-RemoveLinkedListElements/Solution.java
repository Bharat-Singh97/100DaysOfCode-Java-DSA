/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        
        // Step 1: Remove matching nodes from beginning
        while(head != null && head.val == val) {
            head = head.next;
        }

        // Step 2: Initialize current reference
        ListNode curr = head;

        // Step 3: Remove matching nodes from remaining list
        while(curr != null && curr.next != null) {

            if(curr.next.val == val) {

                // Delete the next node
                curr.next = curr.next.next;

            } else {

                // Move to the next node
                curr = curr.next;
            }
        }

        // Step 4: Return updated head
        return head;
    
   }
        
    
}
