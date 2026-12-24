# Day 91 – Middle of the Linked List

## 1. Problem Information

- Problem: Middle of the Linked List
- LeetCode Problem Number: 876
- Difficulty: Easy
- Language: Java
- Data Structure: Singly Linked List
- Approach: Two-Pass Traversal
- Technique: Node Counting and Reference Manipulation

Problem Link:
https://leetcode.com/problems/middle-of-the-linked-list/

---

## 2. Problem Statement

Given the head of a singly linked list, return the middle
node of the linked list.

If there are two middle nodes, return the second middle node.

We need to return the reference of the middle node, not just
the integer value stored inside that node.

---

## 3. Examples

### Example 1: Odd Number of Nodes

Input:
head = [1,2,3,4,5]

Output:
[3,4,5]

Explanation:

Total nodes = 5
Middle index = 5 / 2 = 2

1 -> 2 -> 3 -> 4 -> 5 -> null
          ^
        Middle

The middle node contains the value 3.

---

### Example 2: Even Number of Nodes

Input:
head = [1,2,3,4,5,6]

Output:
[4,5,6]

Explanation:

Total nodes = 6
Middle index = 6 / 2 = 3

1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
               ^
             Middle

There are two middle nodes containing 3 and 4.

According to the problem requirement, we return the second
middle node.

---

## 4. Constraints

- The number of nodes is in the range [1,100].
- Node values are in the range [1,100].

---

## 5. Understanding the Problem Using 5W1H

### What?

Find and return the middle node of a singly linked list.

### Why?

Finding the middle node is useful when we need to divide
a Linked List into two parts.

### Who?

Developers working with Linked Lists, sorting algorithms,
data structures and reference-based applications.

### Where?

- Merge Sort on Linked Lists
- Palindrome Linked List
- Splitting Linked Lists
- Reordering Linked Lists

### When?

When we need to identify the middle position of a Linked
List without direct index-based access.

### How?

First count the total number of nodes.

Calculate the middle index using integer division.

Traverse again from the head until the middle node is reached.

Return the reference of the middle node.

---

## 6. Approach: Two-Pass Traversal

### First Pass

Count the total number of nodes.

### Calculate Middle Index

mid = count / 2

### Second Pass

Reset the temporary reference to the head.

Move the reference exactly mid times.

### Return

Return the reference of the middle node.

---

## 7. Algorithm

1. Initialize count = 0.
2. Initialize curr = head.
3. Traverse until curr becomes null.
4. Increment count for every node.
5. Calculate mid = count / 2.
6. Reset curr = head.
7. Run a loop from i = 0 to i < mid.
8. Move curr to curr.next in every iteration.
9. Return curr.

---

## 8. Java Solution

```java
class Solution {
    public ListNode middleNode(ListNode head) {

        // Store the total number of nodes
        int count = 0;

        // Temporary reference for traversal
        ListNode curr = head;

        // First traversal: Count total nodes
        while(curr != null) {

            count++;

            curr = curr.next;
        }

        // Calculate the middle index
        int mid = count / 2;

        // Reset reference to the first node
        curr = head;

        // Second traversal: Reach the middle node
        for(int i = 0; i < mid; i++) {

            curr = curr.next;
        }

        // Return the middle node reference
        return curr;
    }
}
```

---

## 9. Line-by-Line Explanation

### int count = 0;

Creates an integer variable to store the total number of nodes.

### ListNode curr = head;

Creates a reference variable pointing to the first node.

It does not create a new node.

Both head and curr initially refer to the same node.

### while(curr != null)

Continue traversal as long as the current reference points
to a valid node.

### count++;

Increase the node count by one.

### curr = curr.next;

Move curr to the next node.

This statement changes the reference variable.

It does not delete or modify any node.

### int mid = count / 2;

Calculate the middle index using integer division.

Java automatically discards the fractional part.

### curr = head;

After the first traversal, curr becomes null.

Reset curr to the first node to start the second traversal.

### for(int i = 0; i < mid; i++)

Move the reference exactly mid times.

### return curr;

Return the reference of the middle node.

All subsequent nodes remain accessible through next references.

---

## 10. Complete Dry Run

Input:

10 -> 20 -> 30 -> 40 -> 50 -> null

### Initial State

count = 0
curr = head

head
 |
 v
10 -> 20 -> 30 -> 40 -> 50 -> null
 ^
curr

### First Traversal

| Iteration | curr before movement | count | curr after movement |
|-----------|----------------------|-------|---------------------|
| 1         | 10                   | 1     | 20                  |
| 2         | 20                   | 2     | 30                  |
| 3         | 30                   | 3     | 40                  |
| 4         | 40                   | 4     | 50                  |
| 5         | 50                   | 5     | null                |

The while loop terminates because curr becomes null.

Final count = 5

### Calculate Middle Index

mid = count / 2

mid = 5 / 2

mid = 2

### Reset Reference

curr = head

10 -> 20 -> 30 -> 40 -> 50 -> null
 ^
curr

### Second Traversal

| i | Condition | Before Movement | After Movement |
|---|-----------|-----------------|----------------|
| 0 | 0 < 2     | 10              | 20             |
| 1 | 1 < 2     | 20              | 30             |
| 2 | 2 < 2     | Loop terminates | 30             |

Final State:

head
 |
 v
10 -> 20 -> 30 -> 40 -> 50 -> null
            ^
           curr

### Return Statement

return curr;

Output:

[30,40,50]

---

## 11. Important Concept: How Does return curr Return the Remaining List?

This was one of my main doubts while solving this problem.

The return statement does not return multiple individual nodes.

It returns only the reference of the middle node.

However, the middle node already contains the reference
of the next node.

For example:

curr.val = 30
curr.next.val = 40
curr.next.next.val = 50

Therefore, starting from curr, we can access:

30 -> 40 -> 50 -> null

The return statement does not perform additional traversal,
copy nodes or print anything.

The calling code can traverse the returned reference and
display all subsequent connected nodes.

Conceptually:

```java
Solution obj = new Solution();

ListNode result = obj.middleNode(head);

while(result != null) {

    System.out.print(result.val + " ");

    result = result.next;
}
```

Output:

30 40 50

This is an illustrative driver code, not the actual internal
implementation of LeetCode.

---

## 12. Does Traversal Delete Previous Nodes?

No.

Consider:

10 -> 20 -> 30 -> 40 -> 50 -> null

After moving curr twice:

head
 |
 v
10 -> 20 -> 30 -> 40 -> 50 -> null
            ^
           curr

Nodes 10 and 20 still exist.

Only curr has moved forward.

The original head remains unchanged.

We can prove this using:

```java
System.out.println(head.val);           // 10
System.out.println(head.next.val);      // 20
System.out.println(head.next.next.val); // 30

System.out.println(curr.val);           // 30
System.out.println(curr.next.val);      // 40
System.out.println(curr.next.next.val); // 50
```

If we execute:

```java
curr = head;
return curr;
```

Output:

[10,20,30,40,50]

This proves that traversal does not delete previous nodes.

---

## 13. Reference Movement vs Node Deletion

| Statement | Meaning |
|-----------|---------|
| curr = curr.next | Move the reference forward |
| curr = head | Reset the reference |
| curr.next = curr.next.next | Bypass the next node |
| curr.next = null | Disconnect subsequent nodes |
| return curr | Return the current node reference |
| return curr.val | Return an integer value |
| System.out.println(curr.val) | Print the current value |

Reference movement changes where a variable points.

Node deletion changes the connections between nodes.

---

## 14. Why Is Separate Even/Odd Checking Not Required?

We do not need:

```java
if(count % 2 == 0) {
    // Even
} else {
    // Odd
}
```

Because integer division handles both cases.

| Total Nodes | count / 2 | Middle Position |
|-------------|-----------|-----------------|
| 1           | 0         | First node      |
| 2           | 1         | Second node     |
| 3           | 1         | Second node     |
| 4           | 2         | Third node      |
| 5           | 2         | Third node      |
| 6           | 3         | Fourth node     |
| 7           | 3         | Fourth node     |
| 8           | 4         | Fifth node      |

For even length, integer division gives the second
middle index when using zero-based indexing.

---

## 15. Why Does This Algorithm Work?

After the first traversal, count contains the exact
number of nodes in the Linked List.

Let the total number of nodes be n.

The required middle index is floor(n / 2).

After resetting curr to head, curr initially points
to index 0.

Every execution of curr = curr.next increases its
position by one.

After exactly floor(n / 2) movements, curr points
to the required middle node.

Therefore, returning curr gives the correct result
for both odd and even length Linked Lists.

---

## 16. Complexity Analysis

### Time Complexity: O(n)

First traversal:

n reference movements.

Second traversal:

floor(n / 2) reference movements.

Total:

T(n) = n + floor(n / 2)

Ignoring constant factors:

T(n) = O(n)

### Auxiliary Space Complexity: O(1)

Only three main variables are used:

- count
- mid
- curr

The loop counter also requires constant space.

No additional arrays, collections or nodes are created.

Therefore, auxiliary space complexity is O(1).

---

## 17. Edge Cases

| Input | Expected Output | Reason |
|-------|-----------------|--------|
| [10] | [10] | Only one node |
| [10,20] | [20] | Second middle |
| [10,20,30] | [20,30] | Odd length |
| [10,20,30,40] | [30,40] | Even length |
| [5,5,5,5] | [5,5] | Position matters, not value |
| [1,2,3,4,5,6] | [4,5,6] | Second middle |
| [] | null | Additional empty-list case |

An empty Linked List is outside the standard problem
constraints, but this implementation also handles it.

---

## 18. Common Mistakes

### Mistake 1: Using the Wrong Data Type

Incorrect:

```java
int curr = head;
```

Correct:

```java
ListNode curr = head;
```

head contains a node reference, not an integer value.

### Mistake 2: Returning count

Incorrect:

```java
return count;
```

The method return type is ListNode, not int.

A return statement also terminates the method.

### Mistake 3: Forgetting to Reset curr

After the first traversal, curr becomes null.

Without resetting it, the second traversal may cause
NullPointerException.

Correct:

```java
curr = head;
```

### Mistake 4: Using i <= mid

Incorrect:

```java
for(int i = 0; i <= mid; i++)
```

This moves curr one extra time.

Correct:

```java
for(int i = 0; i < mid; i++)
```

### Mistake 5: Returning curr.val

Incorrect:

```java
return curr.val;
```

This returns an integer instead of a ListNode reference.

### Mistake 6: Confusing Traversal with Deletion

```java
curr = curr.next;
```

This only moves the reference.

It does not delete the previous node.

---

## 19. Interview Questions and Answers

### Q1. What is a Linked List?

A Linked List is a linear data structure consisting of
nodes connected through references.

Each singly linked node stores data and a reference
to the next node.

### Q2. Why can't we directly access the middle node?

A custom singly Linked List does not support direct
index-based access like an array.

We must follow next references to reach a position.

### Q3. Why do we use a temporary reference?

It allows traversal without changing the original
head reference.

### Q4. Does ListNode curr = head create a new object?

No. It copies the reference stored in head.

Both variables initially refer to the same object.

### Q5. What happens after the first traversal?

count contains the total number of nodes.

curr becomes null.

head remains unchanged.

### Q6. Why do we reset curr to head?

Because the first traversal ends at null.

We need to start again from the first node to reach
the middle position.

### Q7. Why do we divide count by two?

It gives the zero-based middle index using integer
division.

### Q8. Why do we not check even and odd separately?

Integer division already gives the required index
for both cases.

### Q9. What is the middle index for six nodes?

6 / 2 = 3

Index 3 represents the fourth node, which is the
second middle node.

### Q10. Why do we return curr instead of curr.val?

The problem requires the middle node reference,
not just its integer value.

### Q11. Does return curr print anything?

No. It returns a reference to the calling code.

The calling code can traverse and display the
remaining connected nodes.

### Q12. Does curr = curr.next delete a node?

No. It only changes the reference variable.

### Q13. Can we access previous nodes using curr?

Not directly in a singly Linked List.

However, we can access them again using the
original head reference.

### Q14. What happens if we return head?

The complete original Linked List is returned.

### Q15. What happens if we return curr.next?

The returned list starts one node after the
required middle node.

### Q16. What happens if curr.next = null is executed?

It disconnects all subsequent nodes from curr.

Returning curr would then expose only that node.

### Q17. Is the original Linked List modified?

No. The algorithm does not change any node's
value or next reference.

### Q18. Are new nodes created?

No. Existing nodes are accessed using references.

### Q19. What is the time complexity?

O(n), because the algorithm performs one complete
traversal and one partial traversal.

### Q20. Why is the complexity not O(n²)?

The two loops execute sequentially, not inside
one another.

Their time complexities are added, not multiplied.

### Q21. What is the auxiliary space complexity?

O(1), because only a fixed number of variables
are used.

### Q22. Can we use head directly for traversal?

Yes, but moving head would change the local head
reference inside the method.

Using curr preserves that local starting reference.

Java passes object references by value.

### Q23. Can this problem be solved without counting nodes?

Yes. A Slow and Fast Pointer approach can find
the middle in one traversal.

That approach will be studied separately.

### Q24. Does the solution depend on node values?

No. It depends only on the number and positions
of nodes.

### Q25. What is the main limitation of this approach?

It requires a complete traversal to count nodes
and another partial traversal to find the middle.

A single-traversal approach can avoid the
separate counting phase.

---

## 20. Real-Life Analogy

Imagine a train containing five coaches.

Coach 1 -> Coach 2 -> Coach 3 -> Coach 4 -> Coach 5

First, we count all five coaches.

Then we calculate the middle position.

We move from Coach 1 to Coach 3.

Stopping at Coach 3 does not disconnect Coach 1
and Coach 2.

Similarly, returning the location of Coach 3 allows
another person to reach Coach 4 and Coach 5.

This is similar to returning a Linked List node reference.

---

## 21. Concepts Revised

- Singly Linked List
- Linked List Traversal
- Node Counting
- Integer Division
- Zero-Based Indexing
- Reference Variables
- Reference Manipulation
- Reference Resetting
- Node Reference Return
- Traversal vs Deletion
- NullPointerException Prevention
- Time and Space Complexity

---

## 22. Key Learnings

- Traversing a Linked List does not delete previous nodes.
- A reference variable does not create a new node.
- The original head remains unchanged during curr traversal.
- Integer division handles odd and even lengths.
- Returning a node reference does not print anything.
- Subsequent nodes remain accessible through next references.
- Sequential loops do not automatically result in O(n²).
- Understanding reference manipulation is essential for
  solving Linked List problems.

---

## 23. Quick Revision

Problem: Find the middle node.

Approach: Two-Pass Traversal.

First Pass: Count nodes.

Middle Index: count / 2.

Reset: curr = head.

Second Pass: Move curr exactly mid times.

Return: curr.

Time Complexity: O(n).

Auxiliary Space Complexity: O(1).

Original List Modified: No.

New Nodes Created: No.

---

## 24. Related Problems

- LeetCode 206: Reverse Linked List
- LeetCode 21: Merge Two Sorted Lists
- LeetCode 141: Linked List Cycle
- LeetCode 203: Remove Linked List Elements
- LeetCode 147: Insertion Sort List
- LeetCode 234: Palindrome Linked List
- LeetCode 2095: Delete the Middle Node of a Linked List

---

## 25. Progress

Day: 91/100

Problem: Middle of the Linked List

Approach: Two-Pass Traversal

Status: Solution Completed

Days Remaining: 9

Keep Learning. Keep Coding. Keep Improving.
