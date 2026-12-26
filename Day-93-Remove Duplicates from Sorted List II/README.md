# Day 93 - 100 Days of Code | Java DSA

## LeetCode 82 - Remove Duplicates from Sorted List II

Difficulty: Medium

Problem Link:
https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/

## Topics Covered

- Singly Linked List
- Dummy Node / Sentinel Node
- Node Deletion
- Reference Manipulation
- Two References
- Nested While Loops
- Short-Circuit Evaluation
- NullPointerException Prevention
- Time Complexity Analysis
- In-place Algorithm
- Edge Case Handling

---

## 1. Problem Statement

Given the head of a sorted linked list, delete all
nodes that have duplicate values, leaving only
distinct values from the original list.

Return the modified linked list.

Unlike LeetCode 83, we must remove every occurrence
of a repeated value instead of retaining one copy.

## 2. Examples

Example 1:

Input: [1,2,3,3,4,4,5]
Output: [1,2,5]

Example 2:

Input: [1,1,1,2,3]
Output: [2,3]

Example 3:

Input: [1,1,2,2,3,3]
Output: []

Example 4:

Input: [1,2,3]
Output: [1,2,3]

## 3. Constraints

- Number of nodes: 0 to 300.
- Node values: -100 to 100.
- The linked list is sorted in ascending order.

---

## 4. Difference Between LeetCode 82 and 83

| Input       | LC 83 Output | LC 82 Output |
|-------------|--------------|--------------|
| [1,1,2,3]   | [1,2,3]      | [2,3]        |
| [1,1,1]     | [1]          | []           |
| [1,2,2,3,3] | [1,2,3]      | [1]          |
| [1,2,3]     | [1,2,3]      | [1,2,3]      |

LeetCode 83:
Keep one occurrence of every distinct value.

LeetCode 82:
Remove every occurrence of repeated values.

---

## 5. Understanding the Problem Using 5W1H

### What?

Remove all nodes whose values occur more than once
in a sorted linked list.

### Why?

Sometimes retaining one duplicate is not sufficient.
We may need to exclude every record associated
with a repeated value.

### Who?

Developers working with linked data structures,
record processing and data validation.

### Where?

- Data cleaning
- Unique record filtering
- Sorted event processing
- Duplicate identifier detection
- Record validation systems

### When?

When only values appearing exactly once should
remain in the final result.

### How?

Use a dummy node and two references to identify
and bypass complete groups of duplicate nodes.

---

## 6. What Is a Dummy Node?

A dummy node is an additional temporary node
placed before the original head.

It is also known as a sentinel node.

ListNode dummy = new ListNode(0);
dummy.next = head;

Before:

10 -> 10 -> 20 -> 30 -> null

After:

dummy -> 10 -> 10 -> 20 -> 30 -> null

The dummy node provides a predecessor even
for the first node of the original list.

This simplifies deletion at the beginning.

---

## 7. Role of Each Reference

| Reference | Responsibility                  |
|-----------|---------------------------------|
| dummy     | Fixed starting reference        |
| head      | Original first node             |
| prev      | Last retained node or dummy     |
| curr      | Current node under examination  |

Initialization:

ListNode dummy = new ListNode(0);
dummy.next = head;

ListNode prev = dummy;
ListNode curr = head;

---

## 8. Approach: Dummy Node + Two References

Step 1:
Create a dummy node.

Step 2:
Connect the dummy node to head.

Step 3:
Initialize prev to dummy and curr to head.

Step 4:
Traverse while curr and curr.next are not null.

Step 5:
Compare curr.val with curr.next.val.

Step 6:
If both values are equal, use an inner while loop
to reach the last node of the duplicate group.

Step 7:
Bypass the entire duplicate group.

prev.next = curr.next;

Step 8:
If the current node is unique, retain it by
updating prev.

prev = curr;

Step 9:
Move curr forward.

curr = curr.next;

Step 10:
Return dummy.next as the updated head.

---

## 9. Java Solution

```java
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        // Create a dummy node before the original head
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Reference to the last retained node
        ListNode prev = dummy;

        // Reference used for traversal
        ListNode curr = head;

        // Traverse while adjacent nodes exist
        while(curr != null && curr.next != null) {

            // Detect duplicate values
            if(curr.val == curr.next.val) {

                // Reach the last node of the duplicate group
                while(curr.next != null &&
                      curr.val == curr.next.val) {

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
```

---

## 10. Dry Run

Input:

[1,2,3,3,4,4,5]

Initial state:

dummy -> 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5 -> null

prev = dummy
curr = 1

### Iteration 1

curr.val = 1
curr.next.val = 2

Values are different.

prev = curr;
curr = curr.next;

prev = 1
curr = 2

### Iteration 2

curr.val = 2
curr.next.val = 3

Values are different.

prev = 2
curr = first 3

### Iteration 3

curr.val = 3
curr.next.val = 3

Duplicate detected.

Inner while loop moves curr to the last 3.

Before deletion:

dummy -> 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5
              prev      curr

Execute:

prev.next = curr.next;

After deletion:

dummy -> 1 -> 2 -> 4 -> 4 -> 5

prev remains at 2.

curr moves to the first 4.

### Iteration 4

curr.val = 4
curr.next.val = 4

Duplicate detected.

Inner while loop moves curr to the last 4.

Execute:

prev.next = curr.next;

After deletion:

dummy -> 1 -> 2 -> 5 -> null

prev remains at 2.

curr moves to 5.

### Termination

curr.next == null

The outer loop terminates.

return dummy.next;

Final Output:

[1,2,5]

---

## 11. Dry Run Summary Table

| Step | prev  | curr | Operation       | List            |
|------|-------|------|-----------------|-----------------|
| 1    | dummy | 1    | Retain 1        | [1,2,3,3,4,4,5] |
| 2    | 1     | 2    | Retain 2        | [1,2,3,3,4,4,5] |
| 3    | 2     | 3    | Remove all 3s   | [1,2,4,4,5]     |
| 4    | 2     | 4    | Remove all 4s   | [1,2,5]         |
| 5    | 2     | 5    | Loop terminates | [1,2,5]         |

---

## 12. Why Do We Need a Dummy Node?

Consider:

10 -> 10 -> 10 -> 20 -> 30 -> null

All nodes containing 10 must be removed.

The first node has no predecessor.

Without a dummy node, we would need special
logic to update head.

With a dummy node:

dummy -> 10 -> 10 -> 10 -> 20 -> 30 -> null

prev = dummy

After reaching the last duplicate:

prev.next = curr.next;

Result:

dummy -> 20 -> 30 -> null

The same deletion logic works for duplicates
at the beginning, middle and end.

---

## 13. Why Return dummy.next Instead of head?

The original head reference may still point
to a removed node.

Example:

Original:

head -> 10 -> 10 -> 20 -> 30

Modified:

dummy -> 20 -> 30

The dummy node's next reference has been updated,
but the original head reference has not.

return dummy;

Incorrect: Includes the extra dummy node.

return head;

Incorrect when the original head was removed.

return dummy.next;

Correct: Returns the updated first node.

---

## 14. Why prev.next = curr.next?

Consider:

10 -> 20 -> 20 -> 20 -> 30 -> null

prev points to 10.

curr points to the last 20.

curr.next points to 30.

Execute:

prev.next = curr.next;

Result:

10 -> 30 -> null

All three duplicate nodes are bypassed.

### Why Not prev = curr.next?

prev = curr.next;

This only changes the local prev reference.

It does not modify the links between nodes.

Therefore, the duplicate nodes remain connected.

Important:

Moving a reference is not the same as
modifying a node's next reference.

---

## 15. Why Do We Need an Inner While Loop?

Consider:

10 -> 20 -> 20 -> 20 -> 30

Using only an if statement:

if(curr.val == curr.next.val) {
    curr = curr.next;
}

This moves curr only once.

It reaches the second 20, not the last 20.

Therefore, one duplicate may remain.

Correct:

while(curr.next != null &&
      curr.val == curr.next.val) {

    curr = curr.next;
}

This reaches the last node of the entire
duplicate group before deletion.

---

## 16. Why Should prev Not Move After Deletion?

Consider:

10 -> 20 -> 20 -> 30 -> 30 -> 40

After removing all nodes containing 20:

10 -> 30 -> 30 -> 40

prev must remain at 10 because the next group
also contains duplicates.

After removing all nodes containing 30:

10 -> 40

If prev moves to a duplicate node, it may no
longer represent the last retained node.

Rule:

Move prev only when a unique node is retained.

---

## 17. Why Move curr Outside the If-Else Block?

Both situations require forward traversal.

Situation 1:
A duplicate group has been removed.

Situation 2:
A unique node has been retained.

Therefore:

if(duplicateDetected) {
    // Remove duplicate group
} else {
    prev = curr;
}

curr = curr.next;

This avoids repeating the same traversal
statement inside both branches.

---

## 18. Why Use Both Null Conditions?

while(curr != null && curr.next != null)

curr != null:

Ensures that the current node exists.

curr.next != null:

Ensures that the next node exists before
accessing its value.

A duplicate comparison requires two nodes.

If the list contains only one node, no duplicate
comparison is required.

The existing node is already connected to
the retained list.

---

## 19. Short-Circuit Evaluation

Java evaluates && operands from left to right.

If the first condition is false, the second
condition is not evaluated.

Correct:

curr != null && curr.next != null

Incorrect:

curr.next != null && curr != null

When curr is null, the incorrect condition
attempts to access curr.next first.

This causes NullPointerException.

---

## 20. Why Is the Time Complexity O(N)
Despite Nested While Loops?

This was one of the most important interview
questions from today's practice.

The algorithm contains an outer while loop
and an inner while loop.

However, both loops move the same curr
reference forward.

curr never moves backward.

curr never restarts from head.

Consider:

10 -> 20 -> 20 -> 20 -> 30 -> 30 -> 40

Total nodes = 7

| Value | Inner Movements | Outer Movements |
|-------|-----------------|-----------------|
| 10    | 0               | 1               |
| 20    | 2               | 1               |
| 30    | 1               | 1               |
| 40    | 0               | 0               |

Total forward movements = 6.

The final node requires no further movement
because curr.next is null.

Therefore, the total number of operations
grows linearly with the number of nodes.

Time Complexity: O(N)

Nested loops do not automatically mean O(N^2).

---

## 21. When Would Nested Loops Become O(N^2)?

```java
ListNode curr = head;

while(curr != null) {

    ListNode temp = head;

    while(temp != null) {
        temp = temp.next;
    }

    curr = curr.next;
}
```

Here, the inner loop restarts from head for
every outer iteration.

Outer iterations: N

Inner iterations per outer iteration: N

Total operations: N * N

Time Complexity: O(N^2)

This is different from today's algorithm,
where both loops advance the same reference.

---

## 22. Complexity Analysis

| Parameter           | Complexity |
|---------------------|------------|
| Best Case Time      | O(N)       |
| Average Case Time   | O(N)       |
| Worst Case Time     | O(N)       |
| Auxiliary Space     | O(1)       |
| Extra Nodes Created | 1          |

The dummy node requires constant extra space.

The number of additional references does not
increase with the input size.

No array, HashSet or additional result list
is required.

---

## 23. Edge Cases

| Input           | Expected Output |
|-----------------|-----------------|
| []              | []              |
| [1]             | [1]             |
| [1,1]           | []              |
| [1,1,1]         | []              |
| [1,1,2,3]       | [2,3]           |
| [1,2,3,3]       | [1,2]           |
| [1,2,2,3]       | [1,3]           |
| [1,2,3]         | [1,2,3]         |
| [0,0,1,2,3]     | [1,2,3]         |
| [1,1,2,2,3,3]   | []              |
| [-2,-2,-1,0,0]  | [-1]            |
| [1,2,3,3,4,4,5] | [1,2,5]         |

---

## 24. Mistakes Made During Practice

### Mistake 1: Incorrect If-Else Structure

Writing an independent statement between
the if block and its else block.

Incorrect:

if(curr.val == curr.next.val) {
    curr = curr.next;
}

prev.next = curr.next;

else {
    curr = curr.next;
}

An else block must directly follow its
associated if block.

### Mistake 2: Using Only If for Duplicate Traversal

An if statement moves curr only once.

An inner while loop is required to traverse
the complete duplicate group.

### Mistake 3: Moving prev Instead of Updating prev.next

Incorrect:

prev = curr.next;

Correct:

prev.next = curr.next;

Reference movement does not remove nodes.

### Mistake 4: Not Updating prev for Unique Nodes

When a unique node is found, it must become
the last retained node.

prev = curr;

### Mistake 5: Forgetting to Advance curr

curr must move forward after processing
each unique node or duplicate group.

Otherwise, the algorithm may process the
same node repeatedly.

---

## 25. Correctness of the Algorithm

At the beginning of each outer iteration:

- prev represents the last retained node
  or the dummy node.
- curr represents the first unprocessed node.
- All previously processed duplicate groups
  have been removed from the result.

If curr belongs to a duplicate group:

The inner loop reaches the last duplicate.

prev.next = curr.next;

This removes the complete group.

If curr is unique:

prev = curr;

This retains the node.

The current reference then advances.

When the loop terminates, any remaining
single node is already connected to the result.

Therefore, dummy.next points to a linked list
containing only values that appeared once.

---

# 26. Interview Questions and Answers

## Q1. What is a dummy node?

An additional temporary node placed before
the original head to simplify operations.

## Q2. Is a dummy node compulsory?

No. The problem can also be solved by handling
head deletion separately.

## Q3. Why use a dummy node here?

It provides a predecessor for the original
first node and simplifies head deletion.

## Q4. Does a dummy node increase space complexity?

It requires one additional node, which is
constant space. Auxiliary space remains O(1).

## Q5. Can the dummy node contain any value?

Yes. Its value is irrelevant because it does
not participate in duplicate comparisons.

## Q6. What if the dummy value equals head.val?

There is no problem because comparison starts
from curr = head, not from dummy.

## Q7. What is the responsibility of prev?

It represents the last retained node or
the dummy node.

## Q8. What is the responsibility of curr?

It traverses the original nodes and identifies
duplicate groups.

## Q9. Why use two references?

One reference tracks the last retained node,
while the other identifies nodes to remove.

## Q10. Why use prev.next = curr.next?

It connects the last retained node to the
node after the complete duplicate group.

## Q11. Does prev = curr.next delete nodes?

No. It only changes the local reference.

## Q12. Why use an inner while loop?

To reach the last occurrence of a repeated value
before bypassing the complete group.

## Q13. Why not move prev after deletion?

The next group may also contain duplicates.
prev must remain at the last retained node.

## Q14. When should prev move forward?

When the current node is unique.

## Q15. Why return dummy.next?

It represents the updated head without
including the dummy node.

## Q16. What if all nodes are duplicates?

All original nodes are bypassed.

dummy.next becomes null.

The method returns an empty linked list.

## Q17. What if no duplicates exist?

The original linked list is returned unchanged.

## Q18. What if duplicates exist at the end?

The inner loop reaches the final duplicate node.

prev.next becomes null.

The duplicate suffix is removed.

## Q19. Why does sorted order matter?

Equal values appear consecutively in a
sorted linked list.

Adjacent comparisons are sufficient.

## Q20. Can this algorithm work on an unsorted list?

Not reliably. Non-adjacent duplicate values
would not be detected.

A frequency map can be used as an alternative
for unsorted data.

## Q21. Why is the time complexity O(N)?

Both loops advance the same current reference.
The traversal never restarts from head.

## Q22. Do nested loops always mean O(N^2)?

No. Complexity depends on the total number
of operations performed.

## Q23. Why is auxiliary space O(1)?

Only a fixed number of references and one
dummy node are required.

## Q24. Are removed nodes immediately destroyed?

No. In Java, they become eligible for garbage
collection when no reachable references remain.

## Q25. What is the difference between
LeetCode 82 and LeetCode 83?

LeetCode 82 removes every occurrence of
repeated values.

LeetCode 83 retains one occurrence of
each distinct value.

---

## 27. Interview-Ready Explanation

I solved this problem using a dummy node
and two references, prev and curr.

The dummy node simplifies the deletion of
duplicate nodes at the beginning of the list.

The current reference traverses the linked list.

Whenever adjacent values are equal, an inner
while loop moves curr to the last node of
the duplicate group.

I then update prev.next to curr.next to
bypass the entire duplicate group.

If the current node is unique, I update prev
to retain that node.

Finally, I return dummy.next as the updated head.

Although the algorithm contains nested while
loops, its time complexity is O(N) because
both loops move the same current reference
forward without restarting from head.

The auxiliary space complexity is O(1).

---

## 28. Quick Revision

ListNode dummy = new ListNode(0);

Purpose: Create a temporary predecessor.

dummy.next = head;

Purpose: Connect dummy with the original list.

ListNode prev = dummy;

Purpose: Track the last retained node.

ListNode curr = head;

Purpose: Traverse the original nodes.

curr = curr.next;

Purpose: Move the current reference.

prev = curr;

Purpose: Retain a unique node.

prev.next = curr.next;

Purpose: Bypass the entire duplicate group
after curr reaches its last node.

return dummy.next;

Purpose: Return the updated linked list.

---

## 29. Today's Key Learnings

- Dummy nodes simplify head deletion.
- Moving a reference does not delete nodes.
- Updating next changes the linked structure.
- An inner while loop can process a complete group.
- prev must track the last retained node.
- Null checks must follow the correct order.
- Nested loops do not always mean quadratic time.
- Understand the algorithm instead of memorizing it.
- Dry runs help identify logical mistakes.
- Correctness is as important as optimization.

---

## 30. Related Problems

- LeetCode 19 - Remove Nth Node From End of List
- LeetCode 83 - Remove Duplicates from Sorted List
- LeetCode 203 - Remove Linked List Elements
- LeetCode 21 - Merge Two Sorted Lists
- LeetCode 206 - Reverse Linked List
- LeetCode 237 - Delete Node in a Linked List
- LeetCode 876 - Middle of the Linked List

---

## Progress Tracker

Challenge: 100 Days of Code
Day: 93/100
Problem: Remove Duplicates from Sorted List II
Problem Number: 82
Language: Java
Difficulty: Medium
Approach: Dummy Node + Two References
Time Complexity: O(N)
Auxiliary Space Complexity: O(1)
Learning Status: Completed
Days Remaining: 7

Keep Learning. Keep Coding. Keep Improving.
