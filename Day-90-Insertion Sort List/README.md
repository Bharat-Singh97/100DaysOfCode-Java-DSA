# Day 90 - Insertion Sort List

## 100 Days of Code - Java DSA

## Problem Information

- Problem: Insertion Sort List
- LeetCode Number: 147
- Difficulty: Medium
- Topics: Linked List, Sorting, Insertion Sort
- Approach: Iterative In-place Insertion Sort

Problem Link:
https://leetcode.com/problems/insertion-sort-list/

---

## 1. Problem Statement

Given the head of a singly linked list, sort all
its nodes in ascending order using insertion sort
and return the head of the sorted linked list.

The solution reuses existing nodes by modifying
their references instead of swapping their values.

---

## 2. Examples

### Example 1

Input:
head = [4,2,1,3]

Output:
[1,2,3,4]

### Example 2

Input:
head = [-1,5,3,4,0]

Output:
[-1,0,3,4,5]

---

## 3. Constraints

- Number of nodes: 1 to 5000
- -5000 <= Node.val <= 5000

---

## 4. Prerequisite: Linked List Node

LeetCode provides the ListNode class.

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

- val: Integer value stored in the node.
- next: Reference to the next node.

Example:

head
 |
 v
[4] -> [2] -> [1] -> [3] -> null

---

## 5. What Is Insertion Sort?

Insertion Sort is a comparison-based sorting
algorithm that builds a sorted portion one
element at a time.

It takes each element from the unsorted portion
and inserts it into its correct position in
the sorted portion.

### Real-Life Example

Consider arranging playing cards in your hand.

1. Pick the first card.
2. Pick another card.
3. Compare it with the existing cards.
4. Insert it into its correct position.
5. Repeat until all cards are sorted.

Linked List Insertion Sort follows a similar idea.

---

## 6. Array vs Linked List Insertion Sort

| Feature | Array | Linked List |
|---------|-------|-------------|
| Access | Index based | Reference based |
| Insertion | Shift elements | Change references |
| Worst-case time | O(n²) | O(n²) |
| Auxiliary space | O(1) | O(1) |
| Random access | Available | Not available |

In a Linked List, we do not need to shift
elements physically.

We modify the next references to insert nodes
at their correct positions.

---

## 7. Approach: Iterative Insertion Sort

Maintain two logical portions:

1. Sorted Linked List
2. Remaining Unsorted Linked List

Initially:

sorted = null
curr = head

For every node:

- Save the next original node.
- Find the correct sorted position.
- Insert the current node.
- Continue processing the remaining nodes.

Finally, return sorted.

---

## 8. Algorithm

Step 1:
Initialize sorted = null.

Step 2:
Initialize curr = head.

Step 3:
Traverse while curr is not null.

Step 4:
Save curr.next in a temporary reference.

Step 5:
If the sorted list is empty or curr.val is
smaller than or equal to sorted.val, insert
curr at the beginning.

Step 6:
Otherwise, traverse the sorted list to find
the correct insertion position.

Step 7:
Update the node references.

Step 8:
Move curr to the saved next node.

Step 9:
Return the sorted head.

---

## 9. Java Solution

```java
class Solution {
    public ListNode insertionSortList(ListNode head) {

        // Initially sorted list is empty
        ListNode sorted = null;

        // Start traversing original list
        ListNode curr = head;

        while(curr != null) {

            // Save the next original node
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

        // Return sorted Linked List
        return sorted;
    }
}
```

---

## 10. Detailed Code Explanation

### Step 1: Initialize sorted list

```java
ListNode sorted = null;
```

Initially, no nodes have been sorted.

The sorted reference will eventually point
to the first node of the sorted Linked List.

### Step 2: Initialize current reference

```java
ListNode curr = head;
```

The curr reference traverses the original list.

### Step 3: Save the next node

```java
ListNode next = curr.next;
```

This is one of the most important statements.

During insertion, curr.next will be modified.

Without saving its original next reference,
we may lose access to the remaining unsorted
nodes.

### Step 4: Insert at beginning

```java
if(sorted == null || curr.val <= sorted.val) {

    curr.next = sorted;
    sorted = curr;
}
```

This handles two situations:

1. The sorted list is empty.
2. The current value belongs before the first
   node of the sorted list.

Example:

Sorted list:
[20] -> [30] -> null

Current node:
[10]

After insertion:

[10] -> [20] -> [30] -> null

### Step 5: Find correct position

```java
ListNode temp = sorted;

while(temp.next != null &&
      temp.next.val < curr.val) {

    temp = temp.next;
}
```

The temp reference stops at the node immediately
before the correct insertion position.

Example:

Sorted list:
[10] -> [20] -> [40] -> null

Current node:
[30]

The temp reference stops at node 20.

### Step 6: Insert current node

```java
curr.next = temp.next;
temp.next = curr;
```

First, connect curr to the next node.

Then, connect temp to curr.

Before:

temp
 |
 v
[20] -> [40] -> null

curr = [30]

After:

[20] -> [30] -> [40] -> null

### Step 7: Continue traversal

```java
curr = next;
```

Move to the saved original next node.

We cannot simply use curr = curr.next here
because curr.next now belongs to the sorted list.

### Step 8: Return sorted

```java
return sorted;
```

The original head may no longer be the first node.

Therefore, return the head of the sorted list.

---

## 11. Detailed Dry Run

Input:

[4] -> [2] -> [1] -> [3] -> null

Initially:

sorted = null
curr = 4

### Iteration 1

curr = 4
next = 2

Sorted list is empty.

Insert 4 at the beginning.

Sorted:
[4] -> null

Remaining:
[2] -> [1] -> [3] -> null

### Iteration 2

curr = 2
next = 1

2 <= 4 is true.

Insert 2 at the beginning.

Sorted:
[2] -> [4] -> null

Remaining:
[1] -> [3] -> null

### Iteration 3

curr = 1
next = 3

1 <= 2 is true.

Insert 1 at the beginning.

Sorted:
[1] -> [2] -> [4] -> null

Remaining:
[3] -> null

### Iteration 4

curr = 3
next = null

3 <= 1 is false.

Find correct insertion position.

temp = 1

temp.next.val = 2

2 < 3 is true.

Move temp to 2.

temp.next.val = 4

4 < 3 is false.

Insert 3 between 2 and 4.

Sorted:
[1] -> [2] -> [3] -> [4] -> null

Remaining:
null

### Dry Run Summary

| Iteration | Current | Sorted List | Remaining |
|-----------|---------|-------------|-----------|
| Initial | 4 | [] | [4,2,1,3] |
| 1 | 4 | [4] | [2,1,3] |
| 2 | 2 | [2,4] | [1,3] |
| 3 | 1 | [1,2,4] | [3] |
| 4 | 3 | [1,2,3,4] | [] |

Final Output:

[1,2,3,4]

---

## 12. Why Is Reference Assignment Order Important?

Correct order:

```java
curr.next = temp.next;
temp.next = curr;
```

Incorrect order:

```java
temp.next = curr;
curr.next = temp.next;
```

In the incorrect version, temp.next already
points to curr.

Therefore:

curr.next = curr;

This creates a self-loop and may also disconnect
the remaining sorted nodes.

Example:

[20] -> [30]
         ^ |
         | |
         +-+

The correct order preserves the original
connection before replacing it.

---

## 13. Complexity Analysis

### Best-Case Time Complexity: O(n)

For this particular implementation, a descending
list is a best-case example.

Example:

[5,4,3,2,1]

Every new node is inserted directly at the
beginning of the sorted list.

No inner traversal is required.

### Worst-Case Time Complexity: O(n²)

An ascending list with distinct values is a
worst-case example for this implementation.

Example:

[1,2,3,4,5]

Every new node requires traversing the existing
sorted list to find its insertion position.

Total work:

1 + 2 + 3 + ... + (n - 1)

= n(n - 1) / 2

= O(n²)

### Average-Case Time Complexity: O(n²)

For randomly ordered distinct values, finding
insertion positions requires quadratic total
work on average.

### Auxiliary Space Complexity: O(1)

Only a constant number of references are used:

- sorted
- curr
- next
- temp

No additional arrays or collections are created.

### New Nodes Created: 0

The existing nodes are reused.

### In-place Sorting: Yes

### Stable Sorting: No

This implementation inserts a new node before
existing nodes with equal values.

Therefore, equal-valued nodes may change their
original relative order.

---

## 14. Edge Cases

| Input | Expected Output |
|-------|-----------------|
| [1] | [1] |
| [2,1] | [1,2] |
| [1,2,3,4] | [1,2,3,4] |
| [4,3,2,1] | [1,2,3,4] |
| [3,1,3,2] | [1,2,3,3] |
| [5,5,5] | [5,5,5] |
| [-3,-1,-5] | [-5,-3,-1] |
| [0,-1,2] | [-1,0,2] |
| [-5000,5000,0] | [-5000,0,5000] |

The implementation also handles an empty list,
although the official problem requires at least
one node.

---

## 15. Common Mistakes

### Mistake 1: Not saving the original next node

Always save:

```java
ListNode next = curr.next;
```

before modifying curr.next.

### Mistake 2: Reversing insertion statements

Incorrect:

```java
temp.next = curr;
curr.next = temp.next;
```

Correct:

```java
curr.next = temp.next;
temp.next = curr;
```

### Mistake 3: Returning original head

Incorrect:

```java
return head;
```

Correct:

```java
return sorted;
```

### Mistake 4: Missing null checks

Incorrect:

```java
while(temp.next.val < curr.val)
```

Correct:

```java
while(temp.next != null &&
      temp.next.val < curr.val)
```

### Mistake 5: Incorrect traversal after insertion

Incorrect:

```java
curr = curr.next;
```

Correct:

```java
curr = next;
```

### Mistake 6: Assuming two references mean two lists
with separately allocated nodes

The sorted and curr references point to existing
nodes. They do not create copies of those nodes.

---

## 16. Interview Questions and Answers

### Q1. What is Insertion Sort?

A sorting algorithm that gradually builds a
sorted portion by inserting each element into
its correct position.

### Q2. Why use Insertion Sort on a Linked List?

Once the insertion position is found, nodes can
be inserted by changing references in O(1) time.

### Q3. Why initialize sorted with null?

Because initially no nodes have been processed.

### Q4. Why do we save curr.next?

Because curr.next will be modified during
insertion. Saving it preserves access to the
remaining original nodes.

### Q5. Why do we use two loops?

The outer loop processes each original node.

The inner loop searches for the correct insertion
position in the sorted portion.

### Q6. Why check sorted == null?

To handle the first insertion safely without
accessing fields through a null reference.

### Q7. Why use the OR operator?

Either an empty sorted list or a smaller current
value requires insertion at the beginning.

### Q8. How does short-circuit evaluation help?

If sorted == null is true, Java does not evaluate
curr.val <= sorted.val.

This prevents NullPointerException.

### Q9. Why compare temp.next.val?

Because we need the node immediately before
the insertion position.

### Q10. Why not use temp.val?

Checking the next node allows temp to stop
at the predecessor of the insertion position.

### Q11. Why check temp.next != null?

To avoid accessing the value of a null reference
when temp reaches the last node.

### Q12. What happens if the current value is
greater than all sorted values?

The current node is inserted at the end.

### Q13. What happens if the current value is
smaller than all sorted values?

The current node becomes the new sorted head.

### Q14. What happens when duplicate values exist?

All duplicate nodes are retained and the list
remains sorted.

### Q15. Is this implementation stable?

No. Equal-valued nodes may change their original
relative order.

### Q16. How can we make it stable?

Insert each new node after existing nodes with
equal values.

Change the beginning comparison from <= to <.

Change the inner comparison from < to <=.

### Q17. Is this an in-place sorting algorithm?

Yes. It reuses existing nodes and modifies their
connections.

### Q18. Does this solution create new nodes?

No.

### Q19. What is the worst-case time complexity?

O(n²).

### Q20. What is the best-case time complexity?

O(n), when every insertion happens directly
at the beginning.

### Q21. What is the auxiliary space complexity?

O(1).

### Q22. Why return sorted instead of head?

The first node may change after sorting.

The sorted reference points to the new first node.

### Q23. What happens if we reverse the two
insertion statements?

The current node may point to itself, creating
a cycle and disconnecting other nodes.

### Q24. Can Merge Sort sort a Linked List faster?

Yes. Merge Sort can achieve O(n log n) time.

However, LeetCode 147 specifically requires
Insertion Sort.

### Q25. What is the difference between sorted
insertion and insertion sort?

Sorted insertion inserts one node into an
already sorted list.

Insertion sort repeatedly performs sorted
insertion for every node of an unsorted list.

---

## 17. Linked List Insertion vs Deletion

### Traversal

```java
curr = curr.next;
```

### Delete first node

```java
head = head.next;
```

### Delete next node

```java
curr.next = curr.next.next;
```

### Insert at beginning

```java
newNode.next = head;
head = newNode;
```

### Insert after current node

```java
newNode.next = curr.next;
curr.next = newNode;
```

### Save next node before modifying references

```java
ListNode next = curr.next;
```

---

## 18. Real-World Applications

- Arranging playing cards.
- Maintaining small sorted collections.
- Organizing dynamically arriving records.
- Inserting tasks into an ordered list.
- Sorting small datasets with limited extra memory.

Insertion Sort is generally more suitable for
small datasets than large unsorted datasets.

---

## 19. Concepts Learned

- Singly Linked List
- Linked List Traversal
- Sorted Node Insertion
- Insertion at Beginning
- Insertion in Middle
- Insertion at End
- Reference Manipulation
- Head Reference Management
- Insertion Sort
- In-place Sorting
- Stable and Unstable Sorting
- Short-Circuit Evaluation
- NullPointerException Prevention
- Time and Space Complexity

---

## 20. Quick Revision

Initialize sorted list:

```java
ListNode sorted = null;
```

Save next original node:

```java
ListNode next = curr.next;
```

Insert at beginning:

```java
curr.next = sorted;
sorted = curr;
```

Find correct position:

```java
while(temp.next != null &&
      temp.next.val < curr.val) {
    temp = temp.next;
}
```

Insert current node:

```java
curr.next = temp.next;
temp.next = curr;
```

Continue original traversal:

```java
curr = next;
```

Return sorted list:

```java
return sorted;
```

---

## 21. Related LeetCode Problems

- 203. Remove Linked List Elements
- 206. Reverse Linked List
- 21. Merge Two Sorted Lists
- 148. Sort List
- 141. Linked List Cycle

---

## 22. Final Takeaway

Insertion Sort on a Linked List demonstrates
how existing nodes can be rearranged through
reference manipulation.

The most important concepts are preserving
the next original node, finding the correct
insertion position, and updating references
in the correct order.

---

## Progress

Day 90 / 100

Problem: Insertion Sort List (147)

Best-Case Time Complexity: O(n)
Worst-Case Time Complexity: O(n²)
Auxiliary Space Complexity: O(1)

90 Days Completed
10 Days Remaining

Keep Learning. Keep Coding. Keep Improving.
