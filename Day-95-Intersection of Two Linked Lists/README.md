# 🚀 Day 95 — Intersection of Two Linked Lists

## #100DaysOfCode | Java DSA

---

## 1. Problem Information

- Problem: Intersection of Two Linked Lists
- Problem Number: 160
- Platform: LeetCode
- Difficulty: Easy
- Language: Java
- Topics:
  - Linked List
  - HashSet
  - Two Pointers
  - Object Identity
  - Reference Comparison
  - Length Alignment
  - Time and Space Optimization

Problem Link:
https://leetcode.com/problems/intersection-of-two-linked-lists/

---

## 2. Problem Statement

Given the heads of two singly linked lists, headA and headB,
return the node at which the two lists intersect.

If the two linked lists do not intersect, return null.

An intersection means that both linked lists share the
same node object, not simply the same node value.

The original structure of both linked lists must remain
unchanged.

The linked lists do not contain cycles.

---

## 3. Example 1 — Intersection Exists

List A: 10 → 20 ──┐
                  ├──→ 30 → 40 → null
List B: 50 → 60 ──┘

Output: Reference of node 30

Explanation:

Both linked lists share the actual node containing 30.

All nodes after the intersection are also shared.

---

## 4. Example 2 — Same Values but No Intersection

List A: 10 → 20 → 30 → null

List B: 40 → 20 → 50 → null

Output: null

Explanation:

Both lists contain the value 20.

However, the nodes containing 20 are separate objects.

Therefore, there is no intersection.

---

## 5. Example 3 — Same Head

headA ──┐
        ├──→ 10 → 20 → 30 → null
headB ──┘

Output: Reference of node 10

Both references point to the same first node.

---

## 6. Understanding the ListNode Class

```java
public class ListNode {

    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}
```

Each ListNode object contains:

1. An integer value.
2. A reference to the next node.

The next reference connects one node to another.

LeetCode provides the ListNode class, so we do not need
to define it again when submitting the solution.

---

## 7. Object Identity vs Value Equality

```java
ListNode a = new ListNode(10);
ListNode b = new ListNode(10);

System.out.println(a == b);
System.out.println(a.val == b.val);
```

Output:

false
true

Explanation:

a and b refer to two different objects.

However, both objects contain the same integer value.

Therefore:

a == b

Compares object identity.

a.val == b.val

Compares integer values.

For this problem, we must compare node references.

---

## 8. Understanding Shared Objects

```java
ListNode a = new ListNode(10);
ListNode b = new ListNode(20);
ListNode c = new ListNode(30);

a.next = c;
b.next = c;
```

Memory representation:

a → [10] ──┐
           ├──→ [30] ← c
b → [20] ──┘

Total ListNode objects created: 3

The assignments do not create additional objects.

```java
System.out.println(a == b);
System.out.println(a.next == b.next);
System.out.println(a.next.val == b.next.val);
```

Output:

false
true
true

Both a.next and b.next refer to the same object.

---

## 9. Understanding Object Aliasing

```java
a.next.val = 100;

System.out.println(a.next.val);
System.out.println(b.next.val);
System.out.println(c.val);
```

Output:

100
100
100

Explanation:

All three references access the same object.

Changing the object's value through one reference
is visible through the other references.

This concept is called object aliasing.

---

## 10. Approach 1 — Brute Force

### Intuition

Compare every node of List A with every node of List B.

If two references point to the same object,
return that node.

### Algorithm

1. Initialize curr1 with headA.
2. Initialize curr2 with headB for every outer iteration.
3. Compare curr1 and curr2.
4. Return curr1 if both references are equal.
5. Otherwise, move curr2 forward.
6. After traversing List B, move curr1 forward.
7. Return null if no intersection exists.

### Java Solution

```java
public class Solution {

    public ListNode getIntersectionNode(
            ListNode headA, ListNode headB) {

        ListNode curr1 = headA;

        while(curr1 != null) {

            ListNode curr2 = headB;

            while(curr2 != null) {

                if(curr1 == curr2) {
                    return curr1;
                }

                curr2 = curr2.next;
            }

            curr1 = curr1.next;
        }

        return null;
    }
}
```

---

## 11. Brute Force Dry Run

List A: 10 → 20 → 30 → 40

List B: 50 → 60 → 30 → 40

Nodes 30 and 40 are shared objects.

| Comparison | curr1 | curr2 | Result |
|------------|-------|-------|--------|
| 1 | 10 | 50 | false |
| 2 | 10 | 60 | false |
| 3 | 10 | 30 | false |
| 4 | 10 | 40 | false |
| 5 | 20 | 50 | false |
| 6 | 20 | 60 | false |
| 7 | 20 | 30 | false |
| 8 | 20 | 40 | false |
| 9 | 30 | 50 | false |
| 10 | 30 | 60 | false |
| 11 | 30 | 30 | true |

Return the shared node containing 30.

---

## 12. Brute Force Complexity

Let:

m = Number of nodes in List A
n = Number of nodes in List B

Worst-case time complexity: O(m × n)

Best-case time complexity: O(1)

The best case occurs when both heads refer to the
same object.

Auxiliary space complexity: O(1)

Only a fixed number of references are used.

Example:

m = 100
n = 200

If no intersection exists:

Total comparisons = 100 × 200 = 20,000

---

## 13. Common Mistake — Not Resetting curr2

Incorrect implementation:

```java
ListNode curr1 = headA;
ListNode curr2 = headB;

while(curr1 != null) {

    while(curr2 != null) {

        if(curr1 == curr2) {
            return curr1;
        }

        curr2 = curr2.next;
    }

    curr1 = curr1.next;
}
```

Problem:

After the first inner traversal, curr2 becomes null.

During the next outer iteration, the inner loop
will not execute.

Correct implementation:

```java
while(curr1 != null) {

    ListNode curr2 = headB;

    // Inner traversal
}
```

Can we declare curr2 outside the outer loop?

Yes.

However, we must reset curr2 to headB inside
every outer iteration.

The problem is not the declaration location.
The problem is forgetting to reset the reference.

---

## 14. Approach 2 — HashSet

### Intuition

Instead of repeatedly traversing List B,
store all node references of List A in a HashSet.

Traverse List B once and check whether each
node already exists in the HashSet.

### Why HashSet?

HashSet provides expected O(1) time for:

- add()
- contains()
- remove()

This allows us to avoid nested traversal.

### Algorithm

1. Create HashSet<ListNode>.
2. Traverse List A.
3. Store every node reference.
4. Reset curr to headB.
5. Traverse List B.
6. Check whether the current node exists in the set.
7. Return the current node if found.
8. Otherwise, return null.

---

## 15. HashSet Java Solution

```java
import java.util.HashSet;

public class Solution {

    public ListNode getIntersectionNode(
            ListNode headA, ListNode headB) {

        HashSet<ListNode> set = new HashSet<>();

        ListNode curr = headA;

        // Store all references of List A
        while(curr != null) {

            set.add(curr);

            curr = curr.next;
        }

        // Start traversal of List B
        curr = headB;

        while(curr != null) {

            // Check for a shared node
            if(set.contains(curr)) {
                return curr;
            }

            curr = curr.next;
        }

        return null;
    }
}
```

---

## 16. HashSet Dry Run

List A: 10 → 20 → 30 → 40

List B: 50 → 60 → 30 → 40

Nodes 30 and 40 are shared.

Phase 1:

Store references of List A.

HashSet:

{A1, A2, C1, C2}

A1 = Node containing 10
A2 = Node containing 20
C1 = Shared node containing 30
C2 = Shared node containing 40

These identifiers represent object identities,
not actual memory addresses.

Phase 2:

| Current Node | Object | contains() |
|--------------|--------|------------|
| 50 | B1 | false |
| 60 | B2 | false |
| 30 | C1 | true |

Return C1, the shared node containing 30.

---

## 17. Why HashSet<ListNode>?

Incorrect:

```java
HashSet<Integer> set = new HashSet<>();

set.add(curr.val);
```

This stores node values.

Two different objects can contain the same value.

Correct:

```java
HashSet<ListNode> set = new HashSet<>();

set.add(curr);
```

This stores node references.

For the standard LeetCode ListNode class,
equals() and hashCode() are inherited from Object.

The default equals() method compares object identity.

Therefore, HashSet<ListNode> can identify shared nodes.

Important:

HashSet does not always compare object identity.

Its equality behavior depends on the implementation
of equals() and hashCode().

If ListNode overrides these methods to compare values,
a regular HashSet may no longer be suitable for
detecting reference identity.

An identity-based set can be used in such cases.

---

## 18. My Initial HashSet Mistake

My initial implementation contained an additional
set.add(curr) inside the second traversal.

```java
curr = headB;

while(curr != null) {

    if(set.contains(curr)) {
        return curr;
    }

    set.add(curr);

    curr = curr.next;
}
```

Why is this unnecessary?

We only need to search for List B's nodes
among List A's stored references.

Adding List B's nodes consumes additional memory.

The original implementation remains logically correct
under the problem's acyclic-list guarantee.

However, its worst-case auxiliary space becomes:

O(m + n)

After removing the unnecessary insertion:

O(m)

### Learning

Avoid unnecessary operations even when the
algorithm produces the correct result.

---

## 19. HashSet Complexity

Expected time complexity: O(m + n)

Auxiliary space complexity: O(m)

Explanation:

List A is traversed once to store its references.

List B is traversed at most once to search for
the intersection.

The HashSet stores m node references.

No new ListNode objects are created.

Can we reduce memory further?

Yes.

We can store the shorter list in the HashSet
after determining the lengths.

This reduces auxiliary space to O(min(m, n)).

However, the length difference approach eliminates
the need for a HashSet completely.

---

## 20. Approach 3 — Length Difference

### Intuition

If two singly linked lists intersect, they share
all nodes from the intersection to the end.

The main difficulty is that their starting positions
may have different distances from the end.

We can eliminate this difference by moving the
longer list's reference forward.

### Example

List A: 10 → 20 → 30 ──┐
                       ├──→ 40 → 50 → null
List B:           60 ──┘

Length of List A = 5

Length of List B = 3

Difference = 2

Move List A's reference forward by two nodes.

Now:

curr1 → 30 → 40 → 50 → null

curr2 → 60 → 40 → 50 → null

Both references have three remaining nodes.

Move both references simultaneously.

curr1 → 40
curr2 → 40

Both references now point to the same object.

Return node 40.

---

## 21. Length Difference Algorithm

1. Count the nodes of List A.
2. Count the nodes of List B.
3. Calculate the absolute length difference.
4. Reset both references to their heads.
5. Move the longer list's reference forward.
6. Compare both references.
7. Move both references simultaneously until equal.
8. Return the intersection node or null.

---

## 22. Length Difference Java Solution

```java
public class Solution {

    public ListNode getIntersectionNode(
            ListNode headA, ListNode headB) {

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

        // Step 4: Reset references
        curr1 = headA;
        curr2 = headB;

        // Step 5: Align both references
        if(countA > countB) {

            for(int i = 0; i < diff; i++) {

                curr1 = curr1.next;
            }

        } else {

            for(int i = 0; i < diff; i++) {

                curr2 = curr2.next;
            }
        }

        // Step 6: Find the intersection
        while(curr1 != curr2) {

            curr1 = curr1.next;
            curr2 = curr2.next;
        }

        // Step 7: Return intersection or null
        return curr1;
    }
}
```

---

## 23. Length Difference Dry Run

List A: 10 → 20 → 30 → 40 → 50

List B: 60 → 40 → 50

Nodes 40 and 50 are shared objects.

countA = 5
countB = 3

diff = Math.abs(5 - 3)
diff = 2

| Operation | curr1 | curr2 |
|-----------|-------|-------|
| Reset references | 10 | 60 |
| Move curr1 once | 20 | 60 |
| Move curr1 twice | 30 | 60 |
| Compare references | 30 | 60 |
| Move both forward | 40 | 40 |
| Intersection found | 40 | 40 |

Return the reference of shared node 40.

---

## 24. Why Math.abs()?

```java
int diff = Math.abs(countA - countB);
```

Case 1:

countA = 5
countB = 3

diff = 2

Case 2:

countA = 3
countB = 5

diff = 2

Case 3:

countA = 5
countB = 5

diff = 0

We need a non-negative difference because it
represents the number of nodes to move forward.

The if-else condition determines which reference
must move forward.

---

## 25. What If There Is No Intersection?

List A: 10 → 20 → 30 → null

List B: 40 → 50 → 60 → null

Both lists have equal lengths.

| Iteration | curr1 | curr2 |
|-----------|-------|-------|
| Initial | 10 | 40 |
| 1 | 20 | 50 |
| 2 | 30 | 60 |
| 3 | null | null |

Condition:

```java
while(curr1 != curr2)
```

When both references become null:

null != null

Evaluates to false.

The loop terminates.

```java
return curr1;
```

Returns null.

No NullPointerException occurs because the references
have equal remaining lengths before simultaneous
traversal begins.

---

## 26. Why Length Difference Works

Suppose:

x = Number of unique nodes before intersection in A

y = Number of unique nodes before intersection in B

c = Number of shared nodes

Then:

m = x + c
n = y + c

Length difference:

|m - n| = |x - y|

The common suffix length cancels out.

Moving the longer reference forward by this
difference aligns both references.

They will reach the first shared node together.

If no intersection exists, both references
will reach null together.

---

## 27. Complexity Analysis

Length counting:

O(m + n)

Reference alignment:

O(|m - n|)

Simultaneous traversal:

O(min(m, n))

Overall time complexity:

O(m + n)

Auxiliary space complexity:

O(1)

We only use:

- Two integer counters
- One difference variable
- Two node references
- Loop variables

No additional data structures are required.

---

## 28. Comparison of Approaches

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| Brute Force | O(m × n) | O(1) |
| HashSet | O(m + n) expected | O(m) |
| Length Difference | O(m + n) | O(1) |

Recommended approach among those studied:

Length Difference

Reason:

It achieves linear time complexity and
constant auxiliary space.

Another approach using pointer switching
can achieve the same asymptotic complexity.

That approach is reserved for further practice.

---

## 29. Edge Cases

### Case 1: Both heads are the same object

Return headA.

### Case 2: No intersection

Return null.

### Case 3: Different lengths

Move the longer reference forward by the difference.

### Case 4: Equal lengths

The difference is zero.

Start simultaneous traversal directly.

### Case 5: Intersection at the last node

Return the shared last node.

### Case 6: Same values but different objects

Return null if no actual object is shared.

### Case 7: One list is entirely shared

Return the head of the shorter shared list.

### Case 8: Both heads are null

Return null.

### Case 9: One head is null

Return null.

The last two cases are defensive cases beyond
the standard non-empty input constraints.

---

## 30. 5W1H Technique

### What?

Find the first node object shared by two linked lists.

### Why?

To understand object identity, reference manipulation,
shared structures, and algorithm optimization.

### When?

When two linked structures may share a common suffix.

### Where?

Linked data structures, object graphs, shared dependency
structures, and reference-based programming problems.

### Who?

Software developers working with linked structures,
memory references, collections, and algorithms.

### How?

Compare node identities using brute force,
HashSet, or length alignment.

---

## 31. Ask Yourself — Interview Questions

### Q1. What is an intersection in a linked list?

An intersection occurs when two linked lists
share the same actual node object.

### Q2. Is having the same node value sufficient?

No.

Different objects can contain identical values.

### Q3. Why do we use curr1 == curr2?

Because we need to compare object identity,
not the integer values stored in the nodes.

### Q4. What does curr1.val == curr2.val compare?

It compares the integer values stored
inside the two node objects.

### Q5. Can two references point to the same object?

Yes.

Multiple references can access one object.

### Q6. What is object aliasing?

Object aliasing occurs when multiple references
refer to the same object.

### Q7. Does assigning a reference create a new object?

No.

A reference assignment copies the reference value.

A new ListNode object is created using new.

### Q8. Why must curr2 be reset in brute force?

Because curr2 becomes null after traversing List B.

It must restart from headB for every node of List A.

### Q9. Can curr2 be declared outside the outer loop?

Yes.

However, it must be reset inside every outer iteration.

### Q10. What is brute force's worst-case complexity?

O(m × n) time and O(1) auxiliary space.

### Q11. Why use HashSet?

It provides expected constant-time insertion
and membership checking.

### Q12. Why not use HashSet<Integer>?

It stores values rather than node references.

It may incorrectly identify equal values as
an intersection.

### Q13. Does HashSet always compare object identity?

No.

It uses hashCode() and equals().

Its behavior depends on their implementations.

### Q14. Why is HashSet<ListNode> suitable here?

The standard ListNode class inherits Object's
identity-based equals() implementation.

### Q15. Why should we avoid inserting List B's nodes?

Because only List A's references are required
for membership checking.

Additional insertions consume unnecessary memory.

### Q16. What is HashSet's expected time complexity?

O(m + n).

### Q17. Can we reduce HashSet memory?

Yes.

Store the shorter list to achieve
O(min(m, n)) auxiliary space.

### Q18. Can we solve this without HashSet?

Yes.

The length difference approach uses O(1)
auxiliary space.

### Q19. Why do intersecting lists share a common suffix?

Each singly linked node has only one next reference.

After reaching the same node, both lists
follow the same sequence of next references.

### Q20. Why move the longer list's reference?

To make both references equally distant from the end.

### Q21. What happens when both lengths are equal?

The difference is zero.

No initial movement is required.

### Q22. Why reset references after counting?

Both traversal references become null.

Resetting them allows another traversal.

### Q23. Why use while(curr1 != curr2)?

It stops when both references point to the
same object or both become null.

### Q24. Does this algorithm modify the original lists?

No.

It only changes local traversal references.

No next reference is modified.

### Q25. Why return curr1 instead of curr1.val?

The problem requires the actual intersection
node reference, not its integer value.

---

## 32. Tricky Java Output Questions

### Question 1

```java
ListNode a = new ListNode(20);
ListNode b = new ListNode(20);

System.out.println(a == b);
System.out.println(a.val == b.val);
```

Output:

false
true

Reason:

Different objects with identical values.

### Question 2

```java
ListNode a = new ListNode(20);
ListNode b = a;

System.out.println(a == b);

b.val = 50;

System.out.println(a.val);
```

Output:

true
50

Reason:

Both references point to the same object.

### Question 3

```java
ListNode a = null;
ListNode b = null;

System.out.println(a == b);
System.out.println(a != b);
```

Output:

true
false

Reason:

Both references contain null.

### Question 4

```java
ListNode a = new ListNode(20);
ListNode b = new ListNode(20);

HashSet<ListNode> set = new HashSet<>();

set.add(a);
set.add(b);

System.out.println(set.size());
```

Output:

2

Reason:

The standard ListNode objects have
different identities.

### Question 5

```java
ListNode a = new ListNode(20);
ListNode b = a;

HashSet<ListNode> set = new HashSet<>();

set.add(a);
set.add(b);

System.out.println(set.size());
```

Output:

1

Reason:

Both references point to the same object.

---

## 33. Real-World Analogy

Imagine two roads starting from different locations.

Road A is longer than Road B.

Both roads eventually merge into one common road.

The intersection is the physical point where
both roads merge.

Two separate roads having the same name does
not mean they are physically connected.

Similarly:

Same node value does not mean same node object.

This analogy helps explain why reference
comparison is necessary.

---

## 34. Mistakes and Lessons Learned

Mistake 1:

Confusing node values with node references.

Learning:

Use reference comparison to detect intersection.

Mistake 2:

Not resetting the inner-loop reference.

Learning:

Restart List B for each outer iteration
in the brute-force approach.

Mistake 3:

Adding unnecessary references during HashSet search.

Learning:

Avoid operations that consume additional
memory without improving correctness.

Mistake 4:

Assuming lists must have equal lengths.

Learning:

Align their remaining lengths before
simultaneous traversal.

---

## 35. Concepts Revised

- Singly Linked List
- Java Object References
- Object Identity
- Value Equality
- Object Aliasing
- HashSet
- equals()
- hashCode()
- Nested Loops
- Reference Resetting
- Two Pointers
- Length Alignment
- Math.abs()
- Null Handling
- Time Complexity
- Auxiliary Space Complexity
- Algorithm Optimization

---

## 36. Quick Revision

Intersection = Same node object

curr1 == curr2 = Reference comparison

curr1.val == curr2.val = Value comparison

HashSet<ListNode> = Store node references

Brute Force = O(m × n) time

HashSet = O(m + n) expected time

Length Difference = O(m + n) time

Length Difference = O(1) auxiliary space

Both references become null = No intersection

Changing a local reference does not modify
the original linked list structure.

---

## 37. Related Problems

- LeetCode 141 — Linked List Cycle
- LeetCode 142 — Linked List Cycle II
- LeetCode 876 — Middle of the Linked List
- LeetCode 19 — Remove Nth Node From End of List
- LeetCode 21 — Merge Two Sorted Lists

---

## 38. Final Takeaway

Optimization is not only about reducing time
complexity.

It also requires understanding object identity,
memory consumption, reference manipulation,
and unnecessary operations.

Today, I studied three approaches to the same problem
and improved the solution from quadratic time
to linear time with constant auxiliary space.

---

## 39. Challenge Progress

Day: 95/100

Progress: 95%

Remaining Days: 5

Language: Java

Status: Three approaches studied and implemented.

---

## Author

Bharat Singh Panwar

GitHub:
https://github.com/Bharat-Singh97/JAVA-WorkSpace

#Java #DSA #100DaysOfCode #LinkedList
