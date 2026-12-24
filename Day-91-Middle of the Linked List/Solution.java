class Solution {
    public ListNode middleNode(ListNode head) {

        // Initialize count to store the total number of nodes
        int count = 0;

        // Create a temporary reference for traversal
        ListNode curr = head;

        // First traversal: Count all nodes in the Linked List
        while(curr != null) {

            count++;

            // Move the reference to the next node
            curr = curr.next;
        }

        // Calculate the middle index using integer division
        // For even length, it gives the second middle index
        int mid = count / 2;

        // Reset curr to the first node because
        // curr becomes null after the first traversal
        curr = head;

        // Second traversal: Move curr to the middle node
        for(int i = 0; i < mid; i++) {

            curr = curr.next;
        }

        // Return the reference of the middle node
        // All subsequent nodes remain connected through next
        return curr;
    }
}
