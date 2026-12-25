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
    public ListNode deleteDuplicates(ListNode head) {

        // Initialize temporary reference
        ListNode curr = head;

        // Traverse until the last node
        while(curr != null && curr.next != null) {

            // Compare current and next node values
            if(curr.val == curr.next.val) {

                // Remove the duplicate node
                curr.next = curr.next.next;

            } else {

                // Move forward when values are different
                curr = curr.next;
            }
        }

        // Return the complete modified list
        return head;
    }
}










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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int count = 0;
        ListNode curr = head;

        // Count total nodes
        while(curr != null) {
            count++;
            curr = curr.next;
        }

        // Calculate deletion index
        int index = count - n;

        // Reset reference
        curr = head;

        if(index == 0) {

            // Delete the first node
            head = head.next;

        } else {

            // Traverse to the previous node
            for(int i = 0; i < index - 1; i++) {
                curr = curr.next;
            }

            // Delete the target node
            curr.next = curr.next.next;
        }

        // Return the complete modified list
        return head;
    }
}
