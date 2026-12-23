 class Solution {
    public ListNode insertionSortList(ListNode head) {

        // Initially sorted list is empty
        ListNode sorted = null;

        ListNode curr = head;

        while(curr != null) {

            // Save the next node before changing connections
            ListNode next = curr.next;

            // Insert at beginning of sorted list
            if(sorted == null || curr.val <= sorted.val) {

                curr.next = sorted;
                sorted = curr;

            } else {

                // Find correct insertion position
                ListNode temp = sorted;

                while(temp.next != null &&
                      temp.next.val < curr.val) {

                    temp = temp.next;
                }

                // Insert current node
                curr.next = temp.next;
                temp.next = curr;
            }

            // Process next original node
            curr = next;
        }

        return sorted;
    }
}
