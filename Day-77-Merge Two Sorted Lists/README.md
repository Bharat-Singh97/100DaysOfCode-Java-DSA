# Day 77 – Merge Two Sorted Lists

## Problem Details

- LeetCode: 21. Merge Two Sorted Lists
- Difficulty: Easy
- Language: Java
- Topics: Linked List, Two Pointers, Recursion

Problem Link:
https://leetcode.com/problems/merge-two-sorted-lists/

## Problem Statement

You are given the heads of two sorted linked lists,
list1 and list2.

Merge the two lists into one sorted linked list.

The merged list should be made by splicing together
the nodes of the first two lists.

Return the head of the merged linked list.

## Example 1

Input:
list1 = [1, 2, 4]
list2 = [1, 3, 4]

Output:
[1, 1, 2, 3, 4, 4]

Visualization:

List 1:
1 -> 2 -> 4 -> null

List 2:
1 -> 3 -> 4 -> null

Merged List:
1 -> 1 -> 2 -> 3 -> 4 -> 4 -> null

## Example 2

Input:
list1 = []
list2 = []

Output:
[]

## Example 3

Input:
list1 = []
list2 = [0]

Output:
[0]

========================================
BASIC LINKED LIST CONCEPTS
========================================

## ListNode Structure

```java
class ListNode {

    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}
```

Each node contains two things:

1. val  -> Stores the integer value.
2. next -> Stores the reference to the next node.

## Creating and Connecting Nodes

```java
ListNode first = new ListNode(10);
ListNode second = new ListNode(20);
ListNode third = new ListNode(30);

first.next = second;
second.next = third;

ListNode head = first;
```

Linked List:

head
 |
 v
10 -> 20 -> 30 -> null

## Understanding References

```java
ListNode current = head;
```

This statement does not create a new node.

Both current and head refer to the same node.

```java
current = current.next;
```

This moves the current reference to the next node.

It does not change the head reference.

```java
current.next = newNode;
```

This modifies the actual linked list structure.

## Difference Between null and 0

- null represents the absence of an object reference.
- 0 is a valid integer value.
- A node containing 0 is not a null node.

========================================
APPROACH 1: BRUTE FORCE - ARRAYLIST
========================================

## Intuition

Store all node values from both linked lists
in an ArrayList.

Sort the ArrayList and create a new linked list
using the sorted values.

Note:

This approach is useful for understanding the
problem, but it creates new nodes instead of
splicing the original nodes as requested.

The optimized approach follows the original
problem requirement.

## Algorithm

1. Create an ArrayList.
2. Traverse list1 and store all values.
3. Traverse list2 and store all values.
4. Sort the ArrayList.
5. Create a dummy node.
6. Create new nodes using the sorted values.
7. Return dummy.next.

## Java Code

```java
import java.util.ArrayList;
import java.util.Collections;

class Solution {

    public ListNode mergeTwoLists(
            ListNode list1, ListNode list2) {

        ArrayList<Integer> values = new ArrayList<>();

        // Store values from the first list
        while (list1 != null) {

            values.add(list1.val);

            list1 = list1.next;
        }

        // Store values from the second list
        while (list2 != null) {

            values.add(list2.val);

            list2 = list2.next;
        }

        // Sort all values
        Collections.sort(values);

        // Create a dummy node
        ListNode dummy = new ListNode(0);

        ListNode current = dummy;

        // Create a new sorted linked list
        for (int value : values) {

            current.next = new ListNode(value);

            current = current.next;
        }

        return dummy.next;
    }
}
```

## Dry Run

Input:

list1 = [1, 2, 4]
list2 = [1, 3, 4]

Step 1: Traverse list1

values = [1]
values = [1, 2]
values = [1, 2, 4]

Step 2: Traverse list2

values = [1, 2, 4, 1]
values = [1, 2, 4, 1, 3]
values = [1, 2, 4, 1, 3, 4]

Step 3: Sort the ArrayList

values = [1, 1, 2, 3, 4, 4]

Step 4: Create a new linked list

dummy -> 1
dummy -> 1 -> 1
dummy -> 1 -> 1 -> 2
dummy -> 1 -> 1 -> 2 -> 3
dummy -> 1 -> 1 -> 2 -> 3 -> 4
dummy -> 1 -> 1 -> 2 -> 3 -> 4 -> 4

Step 5: Return dummy.next

Output:

1 -> 1 -> 2 -> 3 -> 4 -> 4 -> null

## Complexity Analysis

Let:

n = Number of nodes in list1
m = Number of nodes in list2

Traversing both lists: O(n + m)

Sorting: O((n + m) log(n + m))

Creating new nodes: O(n + m)

Time Complexity:
O((n + m) log(n + m))

Auxiliary Space Complexity:
O(n + m)

New output nodes:
O(n + m)

## Drawbacks

- Uses extra memory.
- Creates new linked list nodes.
- Performs unnecessary sorting.
- Does not utilize the fact that both lists
  are already sorted.
- Does not splice the original nodes.

========================================
APPROACH 2: OPTIMIZED - TWO POINTERS
========================================

## Intuition

Both linked lists are already sorted.

Therefore, we do not need to sort them again.

Compare the current nodes of both lists and
connect the smaller node to the merged list.

Continue until one list becomes empty.

Finally, attach the remaining nodes of the
other list.

## Algorithm

1. Create a dummy node.
2. Initialize current = dummy.
3. Traverse while both lists are not null.
4. Compare list1.val and list2.val.
5. Connect the smaller node to current.next.
6. Move the selected list reference forward.
7. Move current forward.
8. Attach the remaining non-empty list.
9. Return dummy.next.

## Java Code

```java
class Solution {

    public ListNode mergeTwoLists(
            ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(0);

        ListNode current = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {

                current.next = list1;

                list1 = list1.next;

            } else {

                current.next = list2;

                list2 = list2.next;
            }

            current = current.next;
        }

        if (list1 != null) {

            current.next = list1;

        } else {

            current.next = list2;
        }

        return dummy.next;
    }
}
```

## Understanding the Dummy Node

```java
ListNode dummy = new ListNode(0);
ListNode current = dummy;
```

Initially:

dummy
  |
  v
 [0] -> null
  ^
  |
current

The dummy node is a temporary starting node.

It simplifies the process of building the
merged linked list.

Without a dummy node, we would need additional
conditions to initialize the head of the
merged linked list.

## Why Is the Dummy Node Value 0?

The value of the dummy node is irrelevant.

We can also write:

```java
ListNode dummy = new ListNode(-1);
```

The dummy node is not included in the final
result because we return dummy.next.

## Understanding current.next = list1

```java
current.next = list1;
```

This connects the existing node of list1
to the merged linked list.

It does not create a new node.

```java
list1 = list1.next;
```

This moves the list1 reference to its next node.

```java
current = current.next;
```

This moves current to the newly selected node.

## Complete Dry Run

Input:

list1 = [1, 2, 4]
list2 = [1, 3, 4]

Initially:

dummy = 0
current = dummy

list1 -> 1 -> 2 -> 4 -> null
list2 -> 1 -> 3 -> 4 -> null

Merged:
dummy

----------------------------------------
Iteration 1
----------------------------------------

list1.val = 1
list2.val = 1

Condition:

1 <= 1 -> true

Execute:

current.next = list1;
list1 = list1.next;
current = current.next;

Selected node: 1 from list1

Merged prefix:

dummy -> 1

Remaining:

list1 = [2, 4]
list2 = [1, 3, 4]

----------------------------------------
Iteration 2
----------------------------------------

list1.val = 2
list2.val = 1

Condition:

2 <= 1 -> false

Execute:

current.next = list2;
list2 = list2.next;
current = current.next;

Selected node: 1 from list2

Merged prefix:

dummy -> 1 -> 1

Remaining:

list1 = [2, 4]
list2 = [3, 4]

----------------------------------------
Iteration 3
----------------------------------------

list1.val = 2
list2.val = 3

Condition:

2 <= 3 -> true

Selected node: 2 from list1

Merged prefix:

dummy -> 1 -> 1 -> 2

Remaining:

list1 = [4]
list2 = [3, 4]

----------------------------------------
Iteration 4
----------------------------------------

list1.val = 4
list2.val = 3

Condition:

4 <= 3 -> false

Selected node: 3 from list2

Merged prefix:

dummy -> 1 -> 1 -> 2 -> 3

Remaining:

list1 = [4]
list2 = [4]

----------------------------------------
Iteration 5
----------------------------------------

list1.val = 4
list2.val = 4

Condition:

4 <= 4 -> true

Selected node: 4 from list1

Merged prefix:

dummy -> 1 -> 1 -> 2 -> 3 -> 4

Remaining:

list1 = null
list2 = [4]

----------------------------------------
While Loop Terminates
----------------------------------------

Condition:

list1 != null && list2 != null

false && true -> false

Now attach the remaining list:

current.next = list2;

Merged List:

dummy -> 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> null

Return:

dummy.next

Final Output:

[1, 1, 2, 3, 4, 4]

Note:

The intermediate diagrams show the selected
merged prefix. Existing next references may
still connect to unprocessed nodes until
they are overwritten or finally attached.

## Dry Run Table

| Iteration | List1 | List2 | Selected | Merged Prefix |
|-----------|-------|-------|----------|---------------|
| 1 | 1 | 1 | 1 (L1) | [1] |
| 2 | 2 | 1 | 1 (L2) | [1,1] |
| 3 | 2 | 3 | 2 (L1) | [1,1,2] |
| 4 | 4 | 3 | 3 (L2) | [1,1,2,3] |
| 5 | 4 | 4 | 4 (L1) | [1,1,2,3,4] |
| Remaining | null | 4 | Attach L2 | [1,1,2,3,4,4] |

## Why Attach the Remaining List Directly?

Suppose:

list1 = null
list2 = [5, 6, 7, 8]

The remaining nodes of list2 are already sorted.

Therefore, there is no need to traverse each
remaining node individually.

```java
current.next = list2;
```

This single statement connects the entire
remaining linked list.

## Can We Shorten the Remaining List Condition?

Yes, using the ternary operator:

```java
current.next = (list1 != null) ? list1 : list2;
```

## Complexity Analysis

Time Complexity:
O(n + m)

Auxiliary Space Complexity:
O(1)

We reuse the existing nodes and only create
one temporary dummy node.

No additional ArrayList or sorting is required.

========================================
APPROACH 3: RECURSION
========================================

## Intuition

Instead of using a loop, recursively select
the smaller node and merge the remaining lists.

Each recursive call solves a smaller version
of the same problem.

## Base Cases

If list1 is null:

```java
return list2;
```

If list2 is null:

```java
return list1;
```

## Java Code

```java
class Solution {

    public ListNode mergeTwoLists(
            ListNode list1, ListNode list2) {

        // Base case
        if (list1 == null) {
            return list2;
        }

        // Base case
        if (list2 == null) {
            return list1;
        }

        if (list1.val <= list2.val) {

            list1.next = mergeTwoLists(
                    list1.next, list2);

            return list1;

        } else {

            list2.next = mergeTwoLists(
                    list1, list2.next);

            return list2;
        }
    }
}
```

## Dry Run

Input:

list1 = [1, 2, 4]
list2 = [1, 3, 4]

Recursive Calls:

Call 1:

merge([1,2,4], [1,3,4])

1 <= 1

Select 1 from list1.

Call 2:

merge([2,4], [1,3,4])

2 > 1

Select 1 from list2.

Call 3:

merge([2,4], [3,4])

2 <= 3

Select 2 from list1.

Call 4:

merge([4], [3,4])

4 > 3

Select 3 from list2.

Call 5:

merge([4], [4])

4 <= 4

Select 4 from list1.

Call 6:

merge(null, [4])

Base case reached.

Return remaining list [4].

## Recursive Call Stack

merge([1,2,4], [1,3,4])
    |
    merge([2,4], [1,3,4])
        |
        merge([2,4], [3,4])
            |
            merge([4], [3,4])
                |
                merge([4], [4])
                    |
                    merge(null, [4])
                    |
                    Return [4]

## Stack Unwinding

Call 6 returns:

4

Call 5 connects:

4 -> 4

Call 4 connects:

3 -> 4 -> 4

Call 3 connects:

2 -> 3 -> 4 -> 4

Call 2 connects:

1 -> 2 -> 3 -> 4 -> 4

Call 1 connects:

1 -> 1 -> 2 -> 3 -> 4 -> 4

Final Output:

[1, 1, 2, 3, 4, 4]

## Complexity Analysis

Time Complexity:
O(n + m)

Auxiliary Space Complexity:
O(n + m) in the worst case

The recursive approach reuses existing nodes,
but recursive calls consume stack memory.

For very large linked lists, recursion may
cause StackOverflowError.

========================================
APPROACH COMPARISON
========================================

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| ArrayList + Sorting | O((n+m) log(n+m)) | O(n+m) |
| Iterative Two Pointers | O(n+m) | O(1) |
| Recursion | O(n+m) | O(n+m) |

Best Approach:

Iterative Two Pointers

Reasons:

- Utilizes already sorted linked lists.
- Avoids unnecessary sorting.
- Reuses existing nodes.
- Uses constant auxiliary space.
- Avoids recursive stack overhead.

========================================
EDGE CASES
========================================

1. Both linked lists are empty.

   list1 = null
   list2 = null

   Output: null

2. First linked list is empty.

   list1 = []
   list2 = [1, 2, 3]

   Output: [1, 2, 3]

3. Second linked list is empty.

   list1 = [1, 2, 3]
   list2 = []

   Output: [1, 2, 3]

4. Both lists contain duplicate values.

   list1 = [1, 1, 2]
   list2 = [1, 2, 2]

   Output: [1, 1, 1, 2, 2, 2]

5. Lists contain negative values.

   list1 = [-5, -2, 0]
   list2 = [-4, -1, 3]

   Output: [-5, -4, -2, -1, 0, 3]

6. Lists have different lengths.

   list1 = [1]
   list2 = [2, 3, 4, 5]

   Output: [1, 2, 3, 4, 5]

7. All values in list1 are smaller.

   list1 = [1, 2, 3]
   list2 = [4, 5, 6]

   Output: [1, 2, 3, 4, 5, 6]

8. Both lists contain zero.

   list1 = [0]
   list2 = [0]

   Output: [0, 0]

========================================
COMMON MISTAKES
========================================

Mistake 1:

Returning dummy instead of dummy.next.

This incorrectly includes the temporary
dummy node in the result.

Mistake 2:

Forgetting to move current forward.

```java
current = current.next;
```

This may cause previously created connections
to be overwritten.

Mistake 3:

Forgetting to move list1 or list2 forward.

This may cause an infinite loop.

Mistake 4:

Using || instead of && without handling
null references inside the loop.

```java
while (list1 != null || list2 != null)
```

Accessing list1.val or list2.val when either
reference is null causes NullPointerException.

Correct for our implementation:

```java
while (list1 != null && list2 != null)
```

Mistake 5:

Forgetting to attach the remaining list.

This causes unprocessed nodes to be missing
from the merged linked list.

Mistake 6:

Creating unnecessary new nodes.

```java
current.next = new ListNode(list1.val);
```

This creates a new object instead of reusing
the original node.

Correct:

```java
current.next = list1;
```

Mistake 7:

Assuming that null and 0 are the same.

A node containing zero is still a valid node.

========================================
INTERVIEW QUESTIONS
========================================

Q1. How can we merge two sorted linked lists?

Ans:

We can use the two-pointer technique or
recursion to compare and connect existing nodes.

Q2. Why do we use a dummy node?

Ans:

A dummy node simplifies the initialization
and construction of the merged linked list.

It avoids special conditions for the first node.

Q3. Why return dummy.next instead of dummy?

Ans:

The dummy node is temporary and should not
be included in the final linked list.

Q4. Does current = dummy create a new node?

Ans:

No. It copies the object reference.

Both variables initially refer to the same node.

Q5. Does current = current.next change dummy?

Ans:

No. It only changes the current reference.

The dummy reference remains unchanged.

Q6. Does current.next = list1 create a new node?

Ans:

No. It connects an existing node to the
merged linked list.

Q7. Why is the time complexity O(n + m)?

Ans:

Each node is processed at most once during
the merge, and the remaining list is attached
directly.

Q8. Why is the auxiliary space O(1)?

Ans:

We reuse existing nodes and use only a
constant number of additional references
and one dummy node.

Q9. Can we merge without a dummy node?

Ans:

Yes. However, we need additional logic
to initialize the merged head.

Q10. Why do we use <= instead of <?

Ans:

Both conditions produce a sorted result.

Using <= selects the node from list1 first
when the values are equal.

Q11. Why not sort both lists again?

Ans:

Both lists are already sorted.

Sorting introduces unnecessary time and
space overhead.

Q12. Why is recursion not O(1) space?

Ans:

Every recursive call creates a stack frame.

In the worst case, the recursion depth
is proportional to n + m.

Q13. Can recursion cause StackOverflowError?

Ans:

Yes. Very deep recursion can exhaust
the available thread stack memory.

Q14. Does the optimized approach modify
the original linked lists?

Ans:

Yes. It rearranges the next references
of existing nodes.

It does not create new nodes for every value.

Q15. What happens if both lists are null?

Ans:

The while loop is skipped.

dummy.next remains null.

The method returns null.

Q16. What happens if one list is null?

Ans:

The while loop is skipped and the
non-empty list is attached directly.

Q17. Can the same algorithm merge unsorted lists?

Ans:

Not directly.

The algorithm assumes both input lists
are already sorted.

Q18. What is the difference between
current.next and current.next.next?

Ans:

current.next refers to the next node.

current.next.next refers to the node
after the next node, provided the
intermediate reference is not null.

Q19. Where are linked list nodes stored?

Ans:

Java objects are conceptually allocated
in heap memory.

Reference variables refer to those objects.

Q20. Where is this merging technique used?

Ans:

- Merge Sort
- Merging sorted data streams
- Combining sorted records
- Merging sorted logs
- Merging multiple sorted linked lists

========================================
KEY LEARNINGS
========================================

- Linked List fundamentals
- ListNode class and constructor
- Node creation and linking
- Head and current references
- Object creation vs reference assignment
- Difference between null and 0
- Linked List traversal
- Dummy Node technique
- Two Pointer technique
- In-place merging
- Reusing existing nodes
- Handling remaining nodes
- Recursion and base cases
- Recursive call stack
- Stack unwinding
- NullPointerException prevention
- Time and space complexity optimization

========================================
RELATED LEETCODE PROBLEMS
========================================

1. LeetCode 206 - Reverse Linked List
2. LeetCode 141 - Linked List Cycle
3. LeetCode 142 - Linked List Cycle II
4. LeetCode 876 - Middle of the Linked List
5. LeetCode 83  - Remove Duplicates from Sorted List
6. LeetCode 23  - Merge k Sorted Lists
7. LeetCode 148 - Sort List
8. LeetCode 88  - Merge Sorted Array
9. LeetCode 160 - Intersection of Two Linked Lists
10. LeetCode 234 - Palindrome Linked List

========================================
QUICK REVISION
========================================

dummy = Temporary starting node

current = Last selected node in merged list

current.next = list1
    -> Connect an existing node

list1 = list1.next
    -> Move list1 reference forward

current = current.next
    -> Move current reference forward

dummy.next
    -> Actual head of merged linked list

Iterative Approach:
Time  = O(n + m)
Space = O(1)

Recursive Approach:
Time  = O(n + m)
Space = O(n + m)

========================================

Day 77/100 Completed
23 Days to Go!

Keep Learning. Keep Coding. Keep Growing.

#100DaysOfCode #Java #DSA #LeetCode
#LinkedList #TwoPointers #Recursion
#ProblemSolving #DataStructures #Algorithms
