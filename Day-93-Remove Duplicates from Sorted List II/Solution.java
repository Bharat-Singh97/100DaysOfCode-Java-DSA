class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        
        
        // Create a dummy node before head
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;


        // Traverse the linked list
        while(curr != null && curr.next != null) {
            
             // Detect duplicate nodes
            if(curr.val == curr.next.val){

                // Reach the last duplicate node
                while(curr.next != null && curr.val == curr.next.val){
                curr = curr.next;
                }
                    // Remove the entire duplicate group
                    prev.next = curr.next;

            } else {
        
         // Retain the unique node
            prev = curr;
         }

         // Move to the next node
         curr = curr.next;

        }
        
       // Return the updated head
        return dummy.next;
    }
}
