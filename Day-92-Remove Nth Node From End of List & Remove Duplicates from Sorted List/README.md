# Day 92 - 100 Days of Code | Java DSA

## Problems Solved

1. LeetCode 19 - Remove Nth Node From End of List
2. LeetCode 83 - Remove Duplicates from Sorted List

## Topics Covered

- Singly Linked List
- Node Counting
- Two-Pass Traversal
- Single-Pass Traversal
- Node Deletion
- Reference Manipulation
- Short-Circuit Evaluation
- NullPointerException Prevention
- In-place Algorithms
- Edge Case Handling

---

# Problem 1: Remove Nth Node From End of List

Problem Number: 19
Difficulty: Medium

Problem Link:
https://leetcode.com/problems/remove-nth-node-from-end-of-list/

## 1. Problem Statement

Given the head of a linked list, remove the nth node
from the end of the list and return its modified head.

## 2. Examples

Example 1:

Input: head = [1,2,3,4,5], n = 2
Output: [1,2,3,5]

Example 2:

Input: head = [1], n = 1
Output: []

Example 3:

Input: head = [1,2], n = 2
Output: [2]

## 3. Constraints

- The number of nodes is between 1 and 30.
- Node values are between 0 and 100.
- 1 <= n <= total number of nodes.

## 4. Understanding the Problem Using 5W1H

### What?

Remove a particular node based on its position
from the end of a linked list.

### Why?

A singly linked list does not support backward
traversal or direct index-based access.

### Who?

Developers working with dynamic data structures,
linked records and sequential data.

### Where?

- Dynamic data management
- Playlist management
- Sequential record deletion
- Task management systems

### When?

When the position of a node from the end is given
instead of its position from the beginning.

### How?

Count the nodes, calculate the deletion index,
reach the previous node and modify its next reference.

## 5. Approach: Two-Pass Traversal

Step 1: Initialize count = 0.

Step 2: Traverse the linked list and count its nodes.

Step 3: Calculate the zero-based deletion index.

        index = count - n

Step 4: Reset curr to head.

Step 5: If index is zero, update head to head.next.

Step 6: Otherwise, traverse to the previous node.

Step 7: Delete the target node by modifying its link.

        curr.next = curr.next.next;

Step 8: Return the modified head.

## 6. Java Solution

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int count = 0;
        ListNode curr = head;

        // Count the total number of nodes
        while(curr != null) {
            count++;
            curr = curr.next;
        }

        // Calculate the zero-based deletion index
        int index = count - n;

        // Reset curr to the first node
        curr = head;

        if(index == 0) {

            // Delete the first node
            head = head.next;

        } else {

            // Reach the node before the target node
            for(int i = 0; i < index - 1; i++) {
                curr = curr.next;
            }

            // Delete the target node
            curr.next = curr.next.next;
        }

        // Return the complete modified linked list
        return head;
    }
}
```

## 7. Dry Run

Input:

10 -> 20 -> 30 -> 40 -> 50 -> null

n = 2

First traversal:

| Current Node | Count |
|--------------|-------|
| 10           | 1     |
| 20           | 2     |
| 30           | 3     |
| 40           | 4     |
| 50           | 5     |

count = 5
n = 2

index = count - n
index = 5 - 2
index = 3

Target node = 40

Reset curr to head.

Second traversal:

| Iteration | curr Before | curr After |
|-----------|-------------|------------|
| i = 0     | 10          | 20         |
| i = 1     | 20          | 30         |

Now curr points to node 30.

Before deletion:

10 -> 20 -> 30 -> 40 -> 50 -> null
            curr

Execute:

curr.next = curr.next.next;

After deletion:

10 -> 20 -> 30 ------> 50 -> null

Node 40 is bypassed.

Return head.

Output: [10,20,30,50]

## 8. Why Do We Use count - n?

The linked list uses zero-based indexing.

For a list containing five nodes:

| Node | Index | Position From End |
|------|-------|-------------------|
| 10   | 0     | 5                 |
| 20   | 1     | 4                 |
| 30   | 2     | 3                 |
| 40   | 3     | 2                 |
| 50   | 4     | 1                 |

Therefore:

Deletion index = total nodes - position from end

## 9. Why index - 1 in the Loop?

We need to reach the previous node, not the
target node itself.

If index = 3, the previous node is at index 2.

Correct:

for(int i = 0; i < index - 1; i++) {
    curr = curr.next;
}

If we use i < index, curr reaches the target
node and the deletion statement removes the
node after the target instead.

It may also cause NullPointerException when
the target is the last node.

## 10. Why Handle Head Deletion Separately?

The first node does not have a previous node.

Therefore, we cannot use the same predecessor
deletion logic.

Instead:

head = head.next;

The second node becomes the new head.

For a single-node list, head.next is null.

## 11. Mistakes Made During Practice

### Mistake 1: Deleting Inside the Traversal Loop

Incorrect:

for(int i = 0; i < index - 1; i++) {
    curr.next = curr.next.next;
}

This deletes nodes repeatedly without moving curr.

Correct:

for(int i = 0; i < index - 1; i++) {
    curr = curr.next;
}

curr.next = curr.next.next;

Traversal and deletion are different operations.

### Mistake 2: Returning curr Instead of head

Incorrect:

return curr;

This returns the list starting from the
current node rather than the complete list.

Correct:

return head;

### Mistake 3: Incorrect Head Update

curr = curr.next;

This changes only the local curr reference.

head = head.next;

This updates the starting reference of the list
within the method, which must then be returned.

## 12. Edge Cases

| Input       | n | Output    |
|-------------|---|-----------|
| [1]         | 1 | []        |
| [1,2]       | 2 | [2]       |
| [1,2]       | 1 | [1]       |
| [1,2,3]     | 3 | [2,3]     |
| [1,2,3]     | 1 | [1,2]     |
| [1,2,3,4,5] | 2 | [1,2,3,5] |

## 13. Complexity Analysis

Let L be the total number of nodes.

First traversal: O(L)

Second traversal: At most O(L)

Total Time Complexity: O(L)

Auxiliary Space Complexity: O(1)

No additional linked list or array is created.

## 14. Can We Optimize It?

Yes.

The two-pointer technique can solve this problem
without counting the total number of nodes first.

A dummy node can also simplify head deletion.

However, today's implemented solution uses
the two-pass node-counting approach.

---

# Problem 2: Remove Duplicates from Sorted List

Problem Number: 83
Difficulty: Easy

Problem Link:
https://leetcode.com/problems/remove-duplicates-from-sorted-list/

## 1. Problem Statement

Given the head of a sorted linked list, delete
all duplicate occurrences such that each element
appears only once.

Return the modified linked list.

## 2. Examples

Example 1:

Input: [1,1,2]
Output: [1,2]

Example 2:

Input: [1,1,2,3,3]
Output: [1,2,3]

Example 3:

Input: [1,1,1,1]
Output: [1]

Example 4:

Input: []
Output: []

## 3. Constraints

- The number of nodes is between 0 and 300.
- Node values are between -100 and 100.
- The linked list is sorted in ascending order.

## 4. Understanding the Problem Using 5W1H

### What?

Remove repeated values while retaining one node
for every distinct value.

### Why?

To eliminate redundant entries from sorted data.

### Who?

Developers working with data cleaning,
data structures and record processing.

### Where?

- Sorted record management
- Duplicate data removal
- Sorted event processing
- Unique value extraction

### When?

When a sorted linked list contains repeated values.

### How?

Compare adjacent nodes and bypass duplicate nodes
without allocating additional data structures.

## 5. Approach: Single-Pass Traversal

Step 1: Initialize curr = head.

Step 2: Check whether curr and curr.next exist.

Step 3: Compare curr.val and curr.next.val.

Step 4: If both values are equal, delete the next node.

Step 5: Otherwise, move curr to the next node.

Step 6: Repeat until the end of the linked list.

Step 7: Return head.

## 6. Java Solution

```java
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        // Initialize current reference
        ListNode curr = head;

        // Check current and next node references
        while(curr != null && curr.next != null) {

            // Compare adjacent node values
            if(curr.val == curr.next.val) {

                // Remove duplicate node
                curr.next = curr.next.next;

            } else {

                // Move forward only when values differ
                curr = curr.next;
            }
        }

        // Return complete modified linked list
        return head;
    }
}
```

## 7. Dry Run

Input:

1 -> 1 -> 1 -> 2 -> 3 -> 3 -> null

| Step | curr | Next | Operation | List          |
|------|------|------|-----------|---------------|
| 1    | 1    | 1    | Delete    | [1,1,2,3,3]   |
| 2    | 1    | 1    | Delete    | [1,2,3,3]     |
| 3    | 1    | 2    | Move      | [1,2,3,3]     |
| 4    | 2    | 3    | Move      | [1,2,3,3]     |
| 5    | 3    | 3    | Delete    | [1,2,3]       |
| 6    | 3    | null | Stop      | [1,2,3]       |

Output: [1,2,3]

## 8. Why Is the Sorted Condition Important?

In a sorted linked list, equal values are adjacent.

Example:

1 -> 1 -> 2 -> 3 -> 3

Therefore, comparing neighboring nodes is enough.

In an unsorted list:

1 -> 2 -> 1 -> 3

The duplicate values are not adjacent.

The same algorithm would not remove all duplicates.

For an unsorted list, a HashSet or another
appropriate approach may be required.

## 9. Why Do We Need Both Null Conditions?

while(curr != null && curr.next != null)

curr != null:

Ensures that the current node exists.

curr.next != null:

Ensures that the next node exists before comparison.

Without these checks, accessing curr.next.val
could cause NullPointerException.

## 10. Short-Circuit Evaluation

Java evaluates the operands of && from left to right.

If the first condition is false, the second
condition is not evaluated.

For an empty linked list:

curr = null;

curr != null       -> false
curr.next != null  -> not evaluated

Therefore, the program remains safe.

## 11. Can We Reverse the Conditions?

Incorrect:

while(curr.next != null && curr != null)

If curr is null, accessing curr.next causes
NullPointerException before the second
condition can be evaluated.

Correct:

while(curr != null && curr.next != null)

Always validate an object reference before
accessing its fields or methods.

## 12. Why Do We Not Move curr After Deletion?

Consider:

1 -> 1 -> 1 -> 2 -> null

After deleting the second node:

1 -> 1 -> 2 -> null

Another duplicate still exists.

Therefore, curr must remain at the first node
to compare it with its new next node.

## 13. Tricky Interview Question

What happens if we remove the else block?

```java
while(curr != null && curr.next != null) {

    if(curr.val == curr.next.val) {
        curr.next = curr.next.next;
    }

    curr = curr.next;
}
```

Input:

[1,1,1,2,3]

Expected output:

[1,2,3]

Actual output:

[1,1,2,3]

Reason:

The current reference moves immediately after
deletion and skips a necessary comparison.

## 14. Edge Cases

| Input         | Output  |
|---------------|---------|
| []            | []      |
| [1]           | [1]     |
| [1,1]         | [1]     |
| [1,1,1,1]     | [1]     |
| [1,2,3]       | [1,2,3] |
| [-2,-2,0,0,1] | [-2,0,1]|

## 15. Complexity Analysis

Time Complexity: O(L)

Every iteration either removes one node or
moves the current reference forward.

Auxiliary Space Complexity: O(1)

No HashSet, array or additional nodes are required.

---

# Combined Interview Questions and Answers

## Q1. What is a singly linked list?

A linear data structure in which each node stores
a value and a reference to the next node.

## Q2. What is head?

A reference to the first node of the linked list.

## Q3. What is curr?

A temporary reference used to traverse or modify
the linked list without unnecessarily changing head.

## Q4. Does curr = head create a new node?

No. Both references initially point to the same node.

## Q5. Does curr = curr.next delete a node?

No. It only moves the current reference forward.

## Q6. How do we delete the next node?

curr.next = curr.next.next;

This bypasses the next node.

## Q7. How do we delete the first node?

head = head.next;

The updated head must be returned to the caller.

## Q8. Why return head instead of curr?

Because head represents the starting point of
the complete modified linked list.

## Q9. Does Java immediately destroy a deleted node?

No. A bypassed node becomes eligible for garbage
collection when it is no longer reachable.

## Q10. Can we access a linked list using an index
like an array?

Not directly. We must traverse the linked list
to reach a particular position.

## Q11. Why is linked list traversal O(L)?

Because nodes are accessed sequentially through
their next references.

## Q12. What is short-circuit evaluation?

The second operand of && is not evaluated
when the first operand is false.

## Q13. What is NullPointerException?

An exception that occurs when code attempts to
access an instance field or method through null.

## Q14. Why compare adjacent nodes in Problem 83?

Because the list is sorted and equal values
appear next to each other.

## Q15. Why keep curr unchanged after deleting
a duplicate?

To check whether another duplicate still exists
immediately after the current node.

## Q16. Can Problem 83 handle an empty list?

Yes. The first null condition becomes false
and the method returns null safely.

## Q17. What happens when all nodes contain
the same value in Problem 83?

All duplicate occurrences are removed except
the first node.

## Q18. What happens when n equals the list
length in Problem 19?

The deletion index becomes zero, so the
first node is removed.

## Q19. What happens when n = 1 in Problem 19?

The last node is removed.

## Q20. Are these in-place algorithms?

Yes. Both modify existing node references
without creating an additional linked list.

## Q21. Why is auxiliary space O(1)?

Only a fixed number of variables and references
are used, regardless of the list length.

## Q22. Can Problem 19 be solved in one pass?

Yes. Using two pointers separated by an
appropriate gap.

## Q23. Is a dummy node compulsory?

No. It is an optional technique that simplifies
special cases such as head deletion.

## Q24. What is the difference between
LeetCode 83 and LeetCode 82?

LeetCode 83 retains one occurrence of each value.

LeetCode 82 removes every node whose value
appears more than once.

Example:

Input: [1,2,2,3]

LeetCode 83 output: [1,2,3]

LeetCode 82 output: [1,3]

## Q25. What is the most important learning
from today's problems?

Understand the difference between moving a
reference and modifying a link between nodes.

---

# Quick Revision

curr = curr.next;

Purpose: Traverse the linked list.

curr.next = curr.next.next;

Purpose: Delete the next node.

head = head.next;

Purpose: Remove the first node.

return curr;

Purpose: Return the list starting from curr.

return head;

Purpose: Return the complete modified list.

curr != null && curr.next != null

Purpose: Safe adjacent-node traversal.

---

# Today's Key Learnings

- Traversal and deletion are different operations.
- Always reach the correct predecessor before deletion.
- Handle head deletion as a special case.
- Return the correct starting reference.
- Do not move curr immediately after duplicate deletion.
- Null checks must be performed in the correct order.
- Sorted data can simplify duplicate removal.
- Understand the logic instead of memorizing code.

# Related Problems

- LeetCode 82 - Remove Duplicates from Sorted List II
- LeetCode 203 - Remove Linked List Elements
- LeetCode 206 - Reverse Linked List
- LeetCode 876 - Middle of the Linked List
- LeetCode 237 - Delete Node in a Linked List

---

# Progress Tracker

Day: 92/100
Problems Solved Today: 2
Language: Java
Status: Completed
Days Remaining: 8

Keep Learning. Keep Coding. Keep Improving.
