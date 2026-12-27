class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        //create a dummy node for the result lisked list
        ListNode dummy = new ListNode(0);


        // Reference to the last node if the result list
        ListNode curr = dummy;
        
         //Initialize carry
        int carry = 0;
        
        //Continue until both lists and carry are exhausted
        while(l1 != null || l2 != null || carry != 0) {

            // Include carry from the previous iteration
            int sum = carry;


            // Add first lists value and move forward
            if(l1 != null){
                sum+=l1.val;
                l1 = l1.next;
            }
            

            // Add second lists value and move forward
            if(l2 != null) {
                sum+=l2.val;
                l2 = l2.next;
            }
            

            //Extract the result digit
            int digit = sum % 10;
            
            //Cal carry for the next iteration
            carry = sum/10;
            
            //Create and connect a new result node
            curr.next = new ListNode(digit);
            
            //Move to the newly created node
            curr = curr.next;
        }

        // Return thr first actual result node
        return dummy.next;
        
    }
}
