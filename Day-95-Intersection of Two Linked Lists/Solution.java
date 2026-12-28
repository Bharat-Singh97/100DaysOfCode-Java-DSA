
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        int countA = 0;
        int countB = 0;

        ListNode curr1 = headA;
        ListNode curr2 = headB;

        // Step 1: Count nodes of List A
        while(curr1 != null) {
            countA++;
            curr1 = curr1.next;
        }

        // Step 2: Count nodes of List B
        while(curr2 != null) {
            countB++;
            curr2 = curr2.next;
        }

        // Step 3: Calculate length difference
        int diff = Math.abs(countA - countB);

        // Step 4: Reset both references
        curr1 = headA;
        curr2 = headB;

        // Step 5: Move the longer list's reference
        if(countA > countB) {

            for(int i = 0; i < diff; i++) {
                curr1 = curr1.next;
            }

        } else {

            for(int i = 0; i < diff; i++) {
                curr2 = curr2.next;
            }
        }

        // Step 6: Compare both node references
        while(curr1 != curr2) {

            curr1 = curr1.next;
            curr2 = curr2.next;
        }

        // Step 7: Return intersection node or null
        return curr1;
    }
}
