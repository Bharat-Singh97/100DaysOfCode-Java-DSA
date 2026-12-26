# Day 89 - Remove Linked List Elements

## 100 Days of Code - Java DSA

## Problem Information

- Problem: Remove Linked List Elements
- LeetCode Problem Number: 203
- Difficulty: Easy
- Topics: Linked List, Node Deletion, Reference Manipulation
- Approach: Iterative Deletion Without Dummy Node

Problem Link:
https://leetcode.com/problems/remove-linked-list-elements/

---

## 1. Problem Statement

Given the head of a singly linked list and an integer
val, remove all nodes whose value is equal to val
and return the updated head of the linked list.

The relative order of the remaining nodes must
remain unchanged.

---

## 2. Examples

### Example 1

Input:
head = [1,2,6,3,4,5,6]
val = 6

Output:
[1,2,3,4,5]

### Example 2

Input:
head = []
val = 1

Output:
[]

### Example 3

Input:
head = [7,7,7,7]
val = 7

Output:
[]

---

## 3. Constraints

- Number of nodes: 0 to 10,000
- 1 <= Node.val <= 50
- 0 <= val <= 50

---

## 4. Prerequisite: Understanding ListNode

LeetCode provides the following ListNode structure:

```java
public class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
```

Each node contains:

1. val: Stores the integer value.
2. next: Stores the reference to the next node.

The last node contains null in its next field.

Example:

head
 |
 v
[10] -> [20] -> [30] -> null

---

## 5. Understanding Linked List Deletion

### A. Traversing a Linked List

```java
curr = curr.next;
```

This moves the current reference to the next node.

It does not modify the structure of the linked list.

### B. Deleting the First Node

```java
head = head.next;
```

Before:

head
 |
 v
[10] -> [20] -> [30] -> null

After:

head
 |
 v
[20] -> [30] -> null

The head now refers to the second node.

### C. Deleting a Middle Node

```java
curr.next = curr.next.next;
```

Before:

curr
 |
 v
[10] -> [20] -> [30] -> null

After:

curr
 |
 v
[10] --------> [30] -> null

Node 20 is bypassed.

### D. Deleting the Last Node

The same statement works for the last node:

```java
curr.next = curr.next.next;
```

If curr.next is the last node, curr.next.next
will be null.

Therefore, curr becomes the last node.

---

## 6. Approach: Iterative Deletion Without Dummy Node

The problem can be divided into two parts:

1. Remove matching nodes from the beginning.
2. Remove matching nodes from the remaining list.

### Algorithm

Step 1:
Check whether head is non-null and its value
matches the target value.

Step 2:
Continue moving head forward until the first
non-matching node is found or head becomes null.

Step 3:
Initialize curr = head.

Step 4:
Traverse the remaining linked list while curr
and curr.next are non-null.

Step 5:
If curr.next.val equals val, bypass the next node.

Step 6:
Otherwise, move curr to the next node.

Step 7:
Return the updated head.

---

## 7. Java Solution

```java
class Solution {
    public ListNode removeElements(ListNode head, int val) {

        // Remove matching nodes from beginning
        while(head != null && head.val == val) {
            head = head.next;
        }

        // Initialize current reference
        ListNode curr = head;

        // Traverse remaining linked list
        while(curr != null && curr.next != null) {

            if(curr.next.val == val) {

                // Delete the matching next node
                curr.next = curr.next.next;

            } else {

                // Move forward only when no deletion occurs
                curr = curr.next;
            }
        }

        // Return updated head
        return head;
    }
}
```

---

## 8. Detailed Code Explanation

### Step 1: Handle matching head nodes

```java
while(head != null && head.val == val) {
    head = head.next;
}
```

The first node requires special handling because
there is no previous node before head.

A while loop is used instead of an if statement
because multiple consecutive nodes at the beginning
may contain the target value.

Example:

[6] -> [6] -> [1] -> [2] -> null

After removing matching head nodes:

[1] -> [2] -> null

### Step 2: Initialize current reference

```java
ListNode curr = head;
```

The current reference is used to traverse the list
without losing the updated head reference.

### Step 3: Check traversal condition

```java
while(curr != null && curr.next != null)
```

Both conditions are necessary because:

- curr may be null when the list is empty.
- curr.next may be null at the end of the list.

This prevents NullPointerException.

### Step 4: Delete matching nodes

```java
if(curr.next.val == val) {
    curr.next = curr.next.next;
}
```

The current node's next reference is updated
to bypass the matching node.

### Step 5: Move forward

```java
else {
    curr = curr.next;
}
```

The current reference moves forward only when
the next node does not match the target value.

This ensures that consecutive matching nodes
are not skipped.

### Step 6: Return updated head

```java
return head;
```

The original first node may have been removed.

Therefore, the updated head must be returned.

---

## 9. Dry Run

Input:

head = [6,6,1,6,6,2,6]
val = 6

### Phase 1: Remove matching head nodes

| Iteration | Head Value | Action | Remaining List |
|-----------|------------|--------|----------------|
| 1 | 6 | Remove head | 6,1,6,6,2,6 |
| 2 | 6 | Remove head | 1,6,6,2,6 |
| 3 | 1 | Stop loop | 1,6,6,2,6 |

Initialize curr = head.

### Phase 2: Remove remaining matching nodes

| Iteration | curr.val | curr.next.val | Action | Remaining List |
|-----------|----------|---------------|--------|----------------|
| 1 | 1 | 6 | Delete | 1,6,2,6 |
| 2 | 1 | 6 | Delete | 1,2,6 |
| 3 | 1 | 2 | Move curr | 1,2,6 |
| 4 | 2 | 6 | Delete | 1,2 |
| 5 | 2 | null reference | Stop | 1,2 |

Final Output:

[1,2]

---

## 10. Why Should We Not Move curr After Deletion?

Consider:

curr
 |
 v
[1] -> [6] -> [6] -> [2] -> null

After deleting the first matching node:

curr
 |
 v
[1] -> [6] -> [2] -> null

If we immediately execute:

```java
curr = curr.next;
```

Then:

        curr
         |
         v
[1] -> [6] -> [2] -> null

Now curr.next.val is 2.

The second matching node containing 6 will
be skipped.

Therefore, curr must remain at the same node
after deletion.

Correct logic:

```java
if(curr.next.val == val) {
    curr.next = curr.next.next;
} else {
    curr = curr.next;
}
```

---

## 11. Complexity Analysis

### Time Complexity: O(n)

Although the solution contains two while loops,
they are sequential, not nested.

Each iteration either removes a node or advances
the current reference.

Therefore, the total number of iterations is
proportional to the number of nodes.

### Auxiliary Space Complexity: O(1)

Only a constant number of references are used.

No additional linked list, array, collection,
or recursive call stack is required.

### In-place Algorithm

Yes.

The existing linked list is modified by changing
its references.

No new nodes are created.

---

## 12. Edge Cases

| Input | Target | Expected Output |
|-------|--------|-----------------|
| [] | 1 | [] |
| [6] | 6 | [] |
| [1] | 6 | [1] |
| [6,1,2] | 6 | [1,2] |
| [1,2,6] | 6 | [1,2] |
| [1,6,6,2] | 6 | [1,2] |
| [6,6,1,2] | 6 | [1,2] |
| [6,6,6] | 6 | [] |
| [1,2,3] | 6 | [1,2,3] |
| [6,1,6,2,6] | 6 | [1,2] |

---

## 13. Common Mistakes

### Mistake 1: Confusing traversal with deletion

Incorrect:

```java
curr = curr.next;
```

This only moves the reference.

Correct for deleting the next node:

```java
curr.next = curr.next.next;
```

### Mistake 2: Incorrect head deletion

Incorrect:

```java
head.next = head.next.next;
```

This deletes the second node, not the first node.

Correct:

```java
head = head.next;
```

### Mistake 3: Using if instead of while

Incorrect:

```java
if(head != null && head.val == val) {
    head = head.next;
}
```

This removes only one matching head node.

Correct:

```java
while(head != null && head.val == val) {
    head = head.next;
}
```

### Mistake 4: Moving curr after every deletion

This can skip consecutive matching nodes.

Move curr only when no deletion occurs.

### Mistake 5: Missing null checks

Incorrect:

```java
while(curr.next != null)
```

This throws NullPointerException if curr is null.

Correct:

```java
while(curr != null && curr.next != null)
```

### Mistake 6: Incorrect condition order

Incorrect:

```java
while(head.val == val && head != null)
```

Accessing head.val before checking head can
cause NullPointerException.

Correct:

```java
while(head != null && head.val == val)
```

---

## 14. Interview Questions and Answers

### Q1. What is a singly linked list?

A linear data structure in which each node
contains data and a reference to the next node.

### Q2. What is the head of a linked list?

The reference to the first node of the list.

### Q3. How do you represent an empty linked list?

```java
ListNode head = null;
```

### Q4. How do you delete the first node?

```java
head = head.next;
```

The head must be non-null before this operation.

### Q5. How do you delete a node after curr?

```java
curr.next = curr.next.next;
```

Both curr and curr.next must be non-null.

### Q6. Does curr = curr.next delete a node?

No. It only moves the current reference forward.

### Q7. Why do we use two while loops?

The first loop handles matching head nodes.
The second handles the remaining matching nodes.

### Q8. Why do we use while instead of if for head?

Because multiple consecutive head nodes may
contain the target value.

### Q9. Why do we check curr.next.val?

Because we need the previous node's reference
to bypass the node being deleted.

### Q10. Why do we not move curr after deletion?

Moving curr immediately can skip another
consecutive matching node.

### Q11. What happens when every node matches?

The first loop removes every node from the
reachable list and head becomes null.

### Q12. What happens when the list is empty?

Both loops are skipped and null is returned.

### Q13. What happens when the target is absent?

The original list is returned unchanged.

### Q14. Why do we return head?

Because deletion may change the first node.

### Q15. What is short-circuit evaluation?

With the && operator, Java evaluates the second
condition only if the first condition is true.

### Q16. How does short-circuit evaluation help here?

It prevents accessing node fields when the
corresponding reference is null.

### Q17. What is the time complexity?

O(n), where n is the number of nodes.

### Q18. What is the auxiliary space complexity?

O(1), because only a constant number of
references are used.

### Q19. Is this an in-place solution?

Yes. It modifies the existing node connections.

### Q20. Are new nodes created?

No. Existing nodes are reused.

### Q21. Does this solution preserve node order?

Yes. Only matching nodes are bypassed.
The remaining nodes maintain their relative order.

### Q22. How are removed nodes released in Java?

A removed node becomes eligible for garbage
collection when it is no longer reachable
through any live reference.

Java manages memory automatically.

### Q23. Do we need free() in Java?

No. Java uses automatic garbage collection.

### Q24. Can we solve this problem recursively?

Yes, but recursion can require O(n) call stack
space, whereas this iterative approach uses O(1)
auxiliary space.

### Q25. Why is this problem important?

It develops an understanding of node references,
safe traversal, in-place deletion, head management,
and consecutive duplicate handling.

---

## 15. Real-World Applications

- Removing completed tasks from a task queue.
- Removing unwanted entries from a playlist.
- Filtering matching records in linked structures.
- Removing expired entries from linked collections.
- Managing dynamically connected data.

---

## 16. Quick Revision

Traversal:

```java
curr = curr.next;
```

Delete first node:

```java
head = head.next;
```

Delete next node:

```java
curr.next = curr.next.next;
```

Remove consecutive matching head nodes:

```java
while(head != null && head.val == val) {
    head = head.next;
}
```

Safe traversal condition:

```java
while(curr != null && curr.next != null)
```

Golden Rule:

After deletion:
    Do not move curr.

When no deletion occurs:
    Move curr forward.

---

## 17. Concepts Learned

- Singly Linked List
- Node Structure
- Head Reference
- Linked List Traversal
- Reference Manipulation
- Head Node Deletion
- Middle Node Deletion
- Last Node Deletion
- Consecutive Matching Nodes
- NullPointerException Prevention
- Short-Circuit Evaluation
- In-place Algorithms
- Garbage Collection
- Time and Space Complexity

---

## 18. Final Takeaway

Linked List deletion is not about shifting
elements like an array.

It is about changing references to bypass
unwanted nodes while preserving the connections
between the remaining nodes.

---

## Progress

Day 89 / 100

Problem: Remove Linked List Elements (203)

Time Complexity: O(n)
Auxiliary Space Complexity: O(1)

89 Days Completed
11 Days Remaining

Keep Learning. Keep Coding. Keep Improving.
