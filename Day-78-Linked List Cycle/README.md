# Day 78 – Linked List Cycle

## Problem Details

- LeetCode: 141. Linked List Cycle
- Difficulty: Easy
- Language: Java
- Topics: Linked List, HashSet, Two Pointers
- Algorithm: Floyd's Cycle Detection Algorithm

Problem Link:
https://leetcode.com/problems/linked-list-cycle/

## Problem Statement

Given the head of a linked list, determine whether
the linked list contains a cycle.

A cycle exists if a node can be reached again by
continuously following the next reference.

Return true if a cycle exists, otherwise return false.

## Example 1

Input: head = [3, 2, 0, -4], pos = 1
Output: true

Index:   0    1    2     3

         3 -> 2 -> 0 -> -4
              ^          |
              |__________|

Explanation:

The last node (-4) points to the node at index 1,
which contains the value 2.

Therefore, the traversal becomes:

3 -> 2 -> 0 -> -4 -> 2 -> 0 -> -4 ...

The traversal never reaches null.

## Example 2

Input: head = [1, 2], pos = 0
Output: true

1 -> 2
^    |
|____|

The last node points to the first node.

## Example 3

Input: head = [1], pos = -1
Output: false

1 -> null

There is no cycle.

## Understanding the pos Parameter

The pos parameter represents the zero-based index
of the node to which the last node is connected.

For head = [3, 2, 0, -4]:

| pos | Last Node Points To | Cycle |
|-----|---------------------|-------|
| -1  | null                | No    |
| 0   | Node 3              | Yes   |
| 1   | Node 2              | Yes   |
| 2   | Node 0              | Yes   |
| 3   | Node -4 itself      | Yes   |

Important:

The pos parameter is used internally by LeetCode
to construct the test case.

It is not passed to the hasCycle() method.

We only receive the head of the linked list.

## Understanding null vs 0

null and 0 are completely different in Java.

- null represents the absence of an object reference.
- 0 is a valid integer value.
- A node containing 0 is still a valid node.
- A reference containing null does not point to a node.

Example:

ListNode node = new ListNode(0);

node.val  = 0
node.next = null

Here, the node exists and contains the value 0,
but it does not point to another node.

## Normal vs Cyclic Linked List

Normal Linked List:

3 -> 2 -> 0 -> -4 -> null

Cyclic Linked List:

3 -> 2 -> 0 -> -4
     ^          |
     |__________|

In a normal singly linked list, the last node's
next reference is null.

In a cyclic linked list, the traversal eventually
returns to an existing node instead of reaching null.

## How a Cycle Is Created Internally

```java
ListNode first = new ListNode(3);
ListNode second = new ListNode(2);
ListNode third = new ListNode(0);
ListNode fourth = new ListNode(-4);

first.next = second;
second.next = third;
third.next = fourth;

// Normal linked list
fourth.next = null;

// Creating a cycle at index 1
fourth.next = second;
```

Initially, the next reference can be null.

However, it can be modified later to point to
another node.

A constructor initializes the reference but does
not make it permanent.

========================================
APPROACH 1: BRUTE FORCE - HASHSET
========================================

## Intuition

If we visit the same node more than once,
the linked list contains a cycle.

Use a HashSet to store previously visited nodes.

## Algorithm

1. Create a HashSet of ListNode.
2. Initialize current = head.
3. Traverse while current is not null.
4. Check whether current already exists in HashSet.
5. If yes, return true.
6. Otherwise, add current to HashSet.
7. Move current to current.next.
8. If current becomes null, return false.

## Java Code

```java
import java.util.HashSet;

public class Solution {
    public boolean hasCycle(ListNode head) {

        HashSet<ListNode> visited = new HashSet<>();

        ListNode current = head;

        while (current != null) {

            if (visited.contains(current)) {
                return true;
            }

            visited.add(current);

            current = current.next;
        }

        return false;
    }
}
```

## Dry Run

Input: [3, 2, 0, -4], pos = 1

Initially:

current = node 3
visited = []

Iteration 1:

current = 3
visited.contains(current) = false
visited = [3]
current moves to 2

Iteration 2:

current = 2
visited.contains(current) = false
visited = [3, 2]
current moves to 0

Iteration 3:

current = 0
visited.contains(current) = false
visited = [3, 2, 0]
current moves to -4

Iteration 4:

current = -4
visited.contains(current) = false
visited = [3, 2, 0, -4]

current moves to node 2 because
the last node points to index 1.

Iteration 5:

current = 2
visited.contains(current) = true

Return true.

Note:
The values shown in the HashSet are for explanation.
The actual HashSet stores node references.

## Why HashSet<ListNode> Instead of HashSet<Integer>?

Consider:

10 -> 20 -> 10 -> 30 -> null

There are duplicate values but no cycle.

HashSet<Integer> would incorrectly detect a cycle
because the value 10 appears twice.

HashSet<ListNode> stores nodes instead of their values.

With LeetCode's ListNode implementation, it detects
whether the same node object is visited again.

## Complexity

Time Complexity: O(n) expected
Auxiliary Space Complexity: O(n)

========================================
APPROACH 2: OPTIMIZED - FLOYD'S ALGORITHM
========================================

Also known as the Tortoise and Hare Algorithm.

## Intuition

Use two references:

- Slow moves one node at a time.
- Fast moves two nodes at a time.

If a cycle exists, both references will eventually
point to the same node.

If there is no cycle, fast will eventually reach
null or a node whose next reference is null.

## Java Code

```java
public class Solution {
    public boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;

            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}
```

## Dry Run

Input: [3, 2, 0, -4], pos = 1

Initially:

slow = 3
fast = 3

Iteration 1:

slow = slow.next
     = 2

fast = fast.next.next
     = 3 -> 2 -> 0
     = 0

slow == fast -> false

Iteration 2:

slow = slow.next
     = 0

fast = fast.next.next
     = 0 -> -4 -> 2
     = 2

Why does fast move to 2 instead of 3?

Because pos = 1.

The last node (-4) points to the node at index 1,
which contains the value 2.

slow == fast -> false

Iteration 3:

slow = slow.next
     = -4

fast = fast.next.next
     = 2 -> 0 -> -4
     = -4

slow == fast -> true

Return true.

## Dry Run Table

| Iteration | Slow Movement | Fast Movement | Same Node |
|-----------|---------------|---------------|-----------|
| Initial   | 3             | 3             | Not checked |
| 1         | 3 -> 2        | 3 -> 2 -> 0   | No |
| 2         | 2 -> 0        | 0 -> -4 -> 2  | No |
| 3         | 0 -> -4       | 2 -> 0 -> -4  | Yes |

## Why Do Slow and Fast Meet?

Imagine two runners on a circular running track.

The slow runner moves one step at a time.

The fast runner moves two steps at a time.

Once both are inside the cycle, the fast runner
gains one node relative to the slow runner during
every iteration.

Eventually, both reach the same node.

## Why Check fast != null && fast.next != null?

The fast pointer moves two steps:

fast = fast.next.next;

If fast or fast.next is null, accessing its next
field would cause a NullPointerException.

Java's short-circuit evaluation prevents this.

## Why Use slow == fast?

We need to compare object references,
not the integer values stored inside nodes.

Correct:

slow == fast

Incorrect:

slow.val == fast.val

Two different nodes can contain the same value.

## Why Compare After Moving?

Initially, both references point to head.

Comparing before movement would incorrectly return
true for every non-empty linked list.

## Complexity

Time Complexity: O(n)
Auxiliary Space Complexity: O(1)

========================================
APPROACH COMPARISON
========================================

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| HashSet | O(n) expected | O(n) |
| Floyd's Algorithm | O(n) | O(1) |

========================================
EDGE CASES
========================================

1. Empty linked list
   head = null
   Output: false

2. Single node without cycle
   1 -> null
   Output: false

3. Single node pointing to itself
   1 -> 1 (same node)
   Output: true

4. Duplicate values without cycle
   1 -> 2 -> 1 -> null
   Output: false

5. Last node pointing to head
   Output: true

6. Last node pointing to a middle node
   Output: true

7. Node containing value 0
   Does not indicate null or a cycle.

========================================
KEY LEARNINGS
========================================

- Linked List internal working
- Node creation and linking
- Object references in Java
- Difference between null and 0
- Normal vs cyclic linked lists
- Understanding the pos parameter
- HashSet and node identity
- Duplicate values vs repeated nodes
- Slow and fast pointer technique
- Floyd's Cycle Detection Algorithm
- Short-circuit evaluation
- NullPointerException prevention
- Space complexity optimization

========================================
INTERVIEW QUESTIONS
========================================

Q1. How can we detect a linked list cycle?

Using HashSet or Floyd's Cycle Detection Algorithm.

Q2. Can the last node point to a middle node?

Yes. This creates a cycle.

Q3. Does a node containing 0 represent null?

No. Zero is an integer value, whereas null
represents the absence of an object reference.

Q4. Is pos passed to the hasCycle method?

No. It is used internally by LeetCode.

Q5. Can duplicate values indicate a cycle?

No. A cycle requires revisiting the same node.

Q6. Why is Floyd's Algorithm preferred?

It detects cycles in O(n) time using O(1)
auxiliary space.

Q7. Can a single node contain a cycle?

Yes, if its next reference points to itself.

Q8. Does Floyd's Algorithm modify the linked list?

No. It only changes local reference variables.

Q9. Is the meeting point always the starting
node of the cycle?

No. Detecting the starting node requires
additional steps, covered in LeetCode 142.

Q10. Can garbage collection reclaim cyclic nodes?

Yes, if those nodes are unreachable from GC roots.

========================================

Day 78/100 Completed
22 Days to Go!

#100DaysOfCode #Java #DSA #LinkedList
