# Day 94 - 100 Days of Code | Java DSA

## LeetCode 2 - Add Two Numbers

Difficulty: Medium

Problem Link:
https://leetcode.com/problems/add-two-numbers/

## Topics Covered

- Singly Linked List
- Dummy Node
- Simultaneous Traversal
- Carry Handling
- Modulus and Division
- Reference Manipulation
- Dynamic Node Creation
- NullPointerException Prevention
- Logical OR Operator
- Independent If Statements
- Integer Overflow
- Auxiliary Space vs Output Space

---

## 1. Problem Statement

Given two non-empty linked lists representing
two non-negative integers, add the two numbers
and return their sum as a linked list.

The digits are stored in reverse order.

Each node contains a single digit.

The resulting linked list must also store
its digits in reverse order.

---

## 2. Examples

### Example 1

Input:

l1 = [2,4,3]
l2 = [5,6,4]

342 + 465 = 807

Output: [7,0,8]

### Example 2

Input:

l1 = [0]
l2 = [0]

Output: [0]

### Example 3

Input:

l1 = [9,9,9]
l2 = [1]

999 + 1 = 1000

Output: [0,0,0,1]

### Example 4

Input:

l1 = [9,9,9]
l2 = [9,9,9]

999 + 999 = 1998

Output: [8,9,9,1]

---

## 3. Constraints

- Each linked list contains 1 to 100 nodes.
- Each node contains a digit from 0 to 9.
- Both lists represent non-negative integers.
- Numbers do not contain leading zeros,
  except the number zero itself.

---

## 4. Understanding the Problem Using 5W1H

### What?

Add two numbers represented by linked lists
without converting the complete numbers into
primitive integer variables.

### Why?

The input numbers may contain more digits
than int or long can represent.

### Who?

Developers working with numerical algorithms,
linked data structures and large-number arithmetic.

### Where?

Related concepts are used in:

- Arbitrary-precision arithmetic
- Scientific computing
- Numerical libraries
- Large-number processing
- Cryptographic mathematics

These are conceptual applications of digit-wise
arithmetic, not necessarily this exact linked
list implementation.

### When?

When numbers are represented as individual digits
and their size may exceed primitive data types.

### How?

Traverse both linked lists simultaneously,
calculate the sum of corresponding digits,
handle carry and construct a new result list.

---

## 5. Why Are Digits Stored in Reverse Order?

Consider:

l1 = [2,4,3]

It represents 342, not 243.

2 is the units digit.
4 is the tens digit.
3 is the hundreds digit.

Addition naturally starts from the units place.

Since a singly linked list supports forward
traversal, reverse order allows us to perform
addition directly from the head.

Java does not automatically reverse linked lists.

Reverse order is explicitly specified by
the problem.

---

## 6. Understanding Modulus and Division

Suppose:

int sum = 15;

int digit = sum % 10;
int carry = sum / 10;

Results:

digit = 5
carry = 1

Modulus returns the remainder.

Integer division returns the quotient.

Formula:

sum = (carry * 10) + digit

| Sum | sum % 10 | sum / 10 |
|-----|----------|----------|
| 7   | 7        | 0        |
| 10  | 0        | 1        |
| 15  | 5        | 1        |
| 18  | 8        | 1        |
| 19  | 9        | 1        |

Maximum possible sum:

9 + 9 + 1 = 19

Therefore, carry can only be 0 or 1.

---

## 7. Approaches

### Approach 1: Convert Into Primitive Numbers

1. Traverse the first linked list.
2. Convert its digits into a number.
3. Repeat for the second linked list.
4. Add both numbers.
5. Convert the result into a linked list.

Example conversion:

```java
long num = 0;
long place = 1;

ListNode curr = head;

while(curr != null) {

    num += curr.val * place;
    place *= 10;

    curr = curr.next;
}
```

This conversion uses a single traversal.

Time Complexity: O(N)

Auxiliary Space: O(1)

However, it is not valid for all problem inputs
because primitive integer arithmetic can overflow.

### Approach 2: BigInteger

Java provides arbitrary-precision arithmetic
through the BigInteger class.

import java.math.BigInteger;

It can represent numbers larger than int or long,
subject to available memory.

However, conversion and large-number arithmetic
require additional operations and storage.

### Approach 3: Digit-by-Digit Addition

Traverse both lists simultaneously.

Add corresponding digits with carry.

Create one result node per calculated digit.

This approach avoids primitive integer overflow
and unnecessary whole-number conversion.

This is the approach implemented today.

---

## 8. Why Use a Dummy Node?

A dummy node is a temporary node placed before
the first actual result node.

ListNode dummy = new ListNode(0);
ListNode curr = dummy;

Initially:

dummy
  |
  v
 [0] -> null
  ^
  |
 curr

The dummy node simplifies insertion.

We do not need separate logic for creating
the first actual result node.

Its value is not part of the final answer.

---

## 9. Role of Each Variable

| Variable | Responsibility                  |
|----------|---------------------------------|
| l1       | Traverse the first input list   |
| l2       | Traverse the second input list  |
| dummy    | Fixed result starting reference |
| curr     | Last node of the result list    |
| carry    | Carry from previous addition    |
| sum      | Current digit addition          |
| digit    | Value of the new result node    |

---

## 10. Algorithm

Step 1:
Create a dummy node.

Step 2:
Initialize curr to dummy.

Step 3:
Initialize carry to zero.

Step 4:
Continue while either input list contains
nodes or carry is non-zero.

Step 5:
Initialize sum with the previous carry.

Step 6:
If l1 exists, add its value and move forward.

Step 7:
If l2 exists, add its value and move forward.

Step 8:
Extract the result digit using sum % 10.

Step 9:
Calculate the new carry using sum / 10.

Step 10:
Create and connect a new result node.

Step 11:
Move curr to the newly created node.

Step 12:
Return dummy.next.

---

## 11. Java Solution

```java
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        // Create a dummy node for the result list
        ListNode dummy = new ListNode(0);

        // Reference to the last result node
        ListNode curr = dummy;

        // Initialize carry
        int carry = 0;

        // Continue until both lists and carry are exhausted
        while(l1 != null || l2 != null || carry != 0) {

            // Include carry from the previous iteration
            int sum = carry;

            // Add first list's value and move forward
            if(l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            // Add second list's value and move forward
            if(l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            // Extract the result digit
            int digit = sum % 10;

            // Calculate carry for the next iteration
            carry = sum / 10;

            // Create and connect a new result node
            curr.next = new ListNode(digit);

            // Move to the newly created node
            curr = curr.next;
        }

        // Return the first actual result node
        return dummy.next;
    }
}
```

---

## 12. Dry Run 1: Equal Length Lists

Input:

l1 = [2,4,3]
l2 = [5,6,4]

Initial state:

dummy -> null
curr = dummy
carry = 0

### Iteration 1

sum = 0 + 2 + 5 = 7

digit = 7 % 10 = 7
carry = 7 / 10 = 0

Result:

dummy -> 7 -> null

### Iteration 2

sum = 0 + 4 + 6 = 10

digit = 10 % 10 = 0
carry = 10 / 10 = 1

Result:

dummy -> 7 -> 0 -> null

### Iteration 3

sum = 1 + 3 + 4 = 8

digit = 8 % 10 = 8
carry = 8 / 10 = 0

Result:

dummy -> 7 -> 0 -> 8 -> null

Both input references are null.

carry = 0

The while loop terminates.

return dummy.next;

Output: [7,0,8]

### Dry Run Table

| Step | l1 | l2 | Old Carry | Sum | Digit | New Carry |
|------|----|----|-----------|-----|-------|-----------|
| 1    | 2  | 5  | 0         | 7   | 7     | 0         |
| 2    | 4  | 6  | 0         | 10  | 0     | 1         |
| 3    | 3  | 4  | 1         | 8   | 8     | 0         |

---

## 13. Dry Run 2: Different Length Lists

Input:

l1 = [9,9]
l2 = [1]

99 + 1 = 100

| Step | l1 Value | l2 Value | Old Carry | Sum | Digit | New Carry |
|------|----------|----------|-----------|-----|-------|-----------|
| 1    | 9        | 1        | 0         | 10  | 0     | 1         |
| 2    | 9        | Absent   | 1         | 10  | 0     | 1         |
| 3    | Absent   | Absent   | 1         | 1   | 1     | 0         |

An absent node contributes zero to the sum.

Result:

dummy -> 0 -> 0 -> 1 -> null

Output: [0,0,1]

---

## 14. Dry Run 3: Maximum Digit Addition

Input:

l1 = [9,9,9]
l2 = [9,9,9]

999 + 999 = 1998

| Step | l1 | l2 | Old Carry | Sum | Digit | New Carry |
|------|----|----|-----------|-----|-------|-----------|
| 1    | 9  | 9  | 0         | 18  | 8     | 1         |
| 2    | 9  | 9  | 1         | 19  | 9     | 1         |
| 3    | 9  | 9  | 1         | 19  | 9     | 1         |
| 4    | 0  | 0  | 1         | 1   | 1     | 0         |

Output: [8,9,9,1]

The while loop executes four times.

The fourth iteration processes the remaining carry.

---

## 15. Why Use the OR Operator?

Correct condition:

while(l1 != null || l2 != null || carry != 0)

The loop continues if at least one condition
is true.

This handles three situations:

1. Both lists contain remaining nodes.
2. Only one list contains remaining nodes.
3. Both lists are exhausted but carry remains.

### Why Not AND?

while(l1 != null && l2 != null)

This stops when either linked list ends.

It cannot correctly handle different lengths.

### Why Not Only Check Both Lists?

while(l1 != null || l2 != null)

This handles different lengths but ignores
the final carry.

Example:

l1 = [9]
l2 = [1]

Incorrect output: [0]
Correct output: [0,1]

---

## 16. Why Initialize Sum With Carry?

int sum = carry;

Carry from the previous digit addition
must be included in the current addition.

Example:

4 + 6 = 10

digit = 0
carry = 1

Next addition:

3 + 4 + 1 = 8

Without including carry, the final result
would be incorrect.

sum is initialized again during each iteration.

carry preserves the previous iteration's value.

---

## 17. Why Use Independent If Statements?

Correct:

```java
if(l1 != null) {
    sum += l1.val;
}

if(l2 != null) {
    sum += l2.val;
}
```

Incorrect:

```java
if(l1 != null) {
    sum += l1.val;
}
else if(l2 != null) {
    sum += l2.val;
}
```

Suppose:

l1.val = 8
l2.val = 7
carry = 1

Independent if statements:

sum = 1 + 8 + 7 = 16

If-else-if:

sum = 1 + 8 = 9

Only the first matching branch executes
in an if-else-if structure.

Both lists must contribute to the addition.

Therefore, independent if statements are required
for this implementation.

---

## 18. Why Move References Inside If Blocks?

Correct:

```java
if(l1 != null) {
    sum += l1.val;
    l1 = l1.next;
}
```

Incorrect:

```java
if(l1 != null) {
    sum += l1.val;
}

l1 = l1.next;
```

If l1 is null, accessing l1.next causes
NullPointerException.

Null checks protect both value access
and next-reference access.

The same rule applies to l2.

---

## 19. Difference Between Null and Zero

ListNode node = null;

No object is referenced.

node.val causes NullPointerException.

ListNode node = new ListNode(0);

A valid node object exists.

node.val returns zero.

A missing node is treated as contributing zero
to the mathematical calculation.

Java does not automatically convert null
into the integer zero.

---

## 20. How Is the Result Linked List Created?

Initially:

ListNode dummy = new ListNode(0);
ListNode curr = dummy;

Both references point to the same node.

### Step 1: Create and Connect

curr.next = new ListNode(5);

dummy -> 5 -> null
  ^
 curr

The new node is connected.

curr has not moved.

### Step 2: Advance the Reference

curr = curr.next;

dummy -> 5 -> null
         ^
        curr

### Step 3: Append Another Node

curr.next = new ListNode(7);
curr = curr.next;

dummy -> 5 -> 7 -> null
              ^
             curr

The result list grows dynamically.

---

## 21. Why Not curr = new ListNode(digit)?

This creates a new node and changes the
local curr reference.

It does not connect the new node to
the previous node.

Correct:

curr.next = new ListNode(digit);
curr = curr.next;

Important distinction:

Reference assignment moves a reference.

Updating next modifies the linked structure.

---

## 22. Why Must curr Move After Insertion?

Suppose:

curr.next = new ListNode(5);

But curr does not move.

During the next iteration:

curr.next = new ListNode(7);

The previous next reference is overwritten.

The node containing 5 becomes disconnected
from the result list.

Therefore, curr must advance after every insertion.

---

## 23. Why Return dummy.next?

Final structure:

dummy -> 7 -> 0 -> 8 -> null
                   ^
                  curr

| Return Statement  | Output    |
|-------------------|-----------|
| return curr;      | [8]       |
| return dummy;     | [0,7,0,8] |
| return dummy.next;| [7,0,8]   |
| return curr.next; | []        |

dummy.next points to the first actual
result node.

The dummy node itself is not part of
the mathematical result.

---

## 24. Integer Overflow

Java int:

32 bits

Maximum value:

2,147,483,647

Java long:

64 bits

Maximum value:

9,223,372,036,854,775,807

The input linked lists may contain up to
100 digits each.

Primitive integer data types cannot represent
all such numbers.

Example:

```java
int num = Integer.MAX_VALUE;

System.out.println(num);
System.out.println(num + 1);
```

Output:

2147483647
-2147483648

This demonstrates integer overflow.

Our digit-by-digit approach avoids this issue.

Maximum individual sum:

9 + 9 + 1 = 19

An int is sufficient for every individual
digit calculation.

---

## 25. Complexity Analysis

Let:

M = length of the first linked list.
N = length of the second linked list.

The while loop executes at most:

max(M,N) + 1

The additional iteration is required
only when a final carry remains.

### Time Complexity

O(max(M,N))

Each input node is processed once.

Each iteration performs constant-time
digit calculations and node insertion.

### Auxiliary Space Complexity

O(1)

We use a fixed number of references,
integer variables and one dummy node.

### Output Space Complexity

O(max(M,N))

A new result linked list is created.

It can contain up to max(M,N) + 1 nodes.

### Additional Space Including Output

O(max(M,N))

| Parameter                 | Complexity  |
|---------------------------|-------------|
| Best Case Time            | O(max(M,N)) |
| Average Case Time         | O(max(M,N)) |
| Worst Case Time           | O(max(M,N)) |
| Auxiliary Space           | O(1)        |
| Output Space              | O(max(M,N)) |
| Space Including Output    | O(max(M,N)) |

---

## 26. Auxiliary Space vs Output Space

Suppose both input lists contain 100 nodes.

The result may contain 101 nodes.

The algorithm allocates:

- One dummy node.
- A fixed number of references.
- A fixed number of integer variables.
- Up to 101 actual result nodes.

The result nodes are counted as output space.

The temporary working memory remains constant.

Therefore:

Auxiliary Space: O(1)

Output Space: O(max(M,N))

O(1) auxiliary space does not necessarily
mean that an algorithm is in-place.

---

## 27. Comparison With Previous Problem

| Feature            | LC 82 | LC 2  |
|--------------------|-------|-------|
| Dummy Node         | Yes   | Yes   |
| Creates Result Nodes| No   | Yes   |
| Modifies Input Links| Yes  | No    |
| Auxiliary Space    | O(1)  | O(1)  |
| In-place Algorithm | Yes   | No    |

LeetCode 82 modifies existing linked list links.

LeetCode 2 creates a separate result list.

---

## 28. Edge Cases

| l1        | l2        | Expected Output |
|-----------|-----------|-----------------|
| [0]       | [0]       | [0]             |
| [1]       | [2]       | [3]             |
| [5]       | [5]       | [0,1]           |
| [9]       | [9]       | [8,1]           |
| [9,9]     | [1]       | [0,0,1]         |
| [1]       | [9,9,9]   | [0,0,0,1]       |
| [2,4,3]   | [5,6,4]   | [7,0,8]         |
| [9,9,9]   | [9,9,9]   | [8,9,9,1]       |
| [0]       | [1,2,3]   | [1,2,3]         |
| [1,2,3]   | [0]       | [1,2,3]         |

---

## 29. Mistakes and Misconceptions During Practice

### Mistake 1: Automatic Reversal

Initial understanding:

Java automatically reverses linked lists.

Correct understanding:

Reverse order is explicitly specified
by the problem.

### Mistake 2: Interchanging Division and Modulus

Incorrect:

int digit = sum / 10;
int carry = sum % 10;

Correct:

int digit = sum % 10;
int carry = sum / 10;

### Mistake 3: Incorrect Conversion Complexity

Initial understanding:

Converting a linked list into a number
always requires O(N^2) time.

Correct understanding:

Fixed-width numerical conversion can be
performed in O(N) time.

Integer overflow is the main limitation
for this problem.

### Other Potential Mistakes

- Using AND instead of OR.
- Ignoring the final carry.
- Accessing a null node.
- Using if-else-if instead of independent if blocks.
- Moving references outside null checks.
- Forgetting to include previous carry.
- Forgetting to advance curr.
- Returning curr instead of dummy.next.

---

## 30. Correctness of the Algorithm

At the beginning of each iteration:

- The result list contains all previously
  calculated digits in the correct order.
- l1 and l2 point to the next unprocessed
  digits or null.
- carry contains the carry generated by
  the previous digit addition.

The algorithm adds the available digits
and the previous carry.

sum % 10 gives the correct current digit.

sum / 10 gives the correct carry for
the next position.

The current digit is appended to the result.

Both available input references advance.

When both input lists are exhausted
and carry is zero, every digit has
been processed.

Therefore, dummy.next represents
the correct mathematical sum.

---

# 31. Interview Questions and Answers

## Q1. What is the purpose of this problem?

To add two numbers represented by linked lists
and return their sum as a new linked list.

## Q2. Why are digits stored in reverse order?

It allows addition to start directly
from the least significant digit.

## Q3. Does Java automatically reverse linked lists?

No. Reverse order is a problem requirement.

## Q4. What is a dummy node?

A temporary node placed before the first
actual result node to simplify insertion.

## Q5. Is a dummy node compulsory?

No. We can maintain separate head and tail
references and handle the first insertion separately.

## Q6. Why initialize carry to zero?

There is no carry before the first addition.

## Q7. Why initialize sum with carry?

To include the carry generated by
the previous digit addition.

## Q8. Why use sum % 10?

It extracts the current result digit.

## Q9. Why use sum / 10?

It calculates the carry using integer division.

## Q10. What is the maximum possible sum?

9 + 9 + 1 = 19.

## Q11. Can carry ever become 2?

No. The maximum sum is 19,
so the maximum carry is 1.

## Q12. Why use OR in the while condition?

To continue when either list contains
remaining nodes or carry is non-zero.

## Q13. Why include carry != 0?

To process a final carry after both
input lists have been exhausted.

## Q14. What happens if the lists have different lengths?

The longer list continues to contribute digits.

Missing nodes contribute zero.

## Q15. Why check l1 and l2 independently?

Both input nodes may exist simultaneously
and both values must be added.

## Q16. Why not use if-else-if?

Only the first matching branch executes,
which can skip the second input digit.

## Q17. Why move references inside if blocks?

To avoid accessing the next field
of a null reference.

## Q18. What does curr.next = new ListNode(digit) do?

It creates a new node and connects it
to the current last result node.

## Q19. Why execute curr = curr.next?

To move curr to the newly created node
for the next insertion.

## Q20. Why return dummy.next?

It points to the first actual result node,
excluding the dummy node.

## Q21. Why not convert both lists into int or long?

The numbers may exceed the representable
range of primitive data types.

## Q22. Can BigInteger solve the problem?

Yes, but it requires additional conversion
and arbitrary-precision arithmetic.

Digit-by-digit addition avoids that overhead.

## Q23. What is the time complexity?

O(max(M,N)), because both lists are
traversed simultaneously.

## Q24. What is the auxiliary space complexity?

O(1), excluding the result linked list.

Output space is O(max(M,N)).

## Q25. Does the algorithm modify the original lists?

No. It advances local references but
does not modify original node values or links.

It creates a separate result linked list.

---

## 32. Interview-Ready Explanation

I solved this problem using a dummy node,
simultaneous linked list traversal and carry handling.

Since the digits are stored in reverse order,
I can perform addition directly from the head.

I initialize the current sum with the previous carry.

Then I independently check both input references
before accessing their values and advancing them.

I calculate the result digit using modulus
and the new carry using integer division.

I create a new result node and append it
to the result linked list.

The loop continues until both input lists
and the remaining carry are exhausted.

Finally, I return dummy.next.

This approach avoids integer overflow because
it never stores the entire input number.

The time complexity is O(max(M,N)).

The auxiliary space complexity is O(1),
excluding the output linked list.

---

## 33. Quick Revision

ListNode dummy = new ListNode(0);

Purpose: Simplify result list creation.

ListNode curr = dummy;

Purpose: Track the last result node.

int carry = 0;

Purpose: Initialize carry.

while(l1 != null || l2 != null || carry != 0)

Purpose: Handle all remaining digits and carry.

int sum = carry;

Purpose: Include previous carry.

sum += l1.val;

Purpose: Add the first available digit.

sum += l2.val;

Purpose: Add the second available digit.

int digit = sum % 10;

Purpose: Extract the current digit.

carry = sum / 10;

Purpose: Calculate the new carry.

curr.next = new ListNode(digit);

Purpose: Create and connect a result node.

curr = curr.next;

Purpose: Advance the result reference.

return dummy.next;

Purpose: Return the complete result list.

---

## 34. Today's Key Learnings

- Reverse order simplifies digit-wise addition.
- Modulus extracts the last digit.
- Division calculates carry.
- OR handles different list lengths.
- Independent if statements process both inputs.
- Null checks prevent invalid field access.
- Dummy nodes simplify linked list construction.
- Reference movement and link modification differ.
- Digit-wise addition avoids integer overflow.
- Auxiliary space and output space are different.
- O(1) auxiliary space does not imply in-place execution.
- Understand the logic instead of memorizing code.

---

## 35. Related Problems

- LeetCode 445 - Add Two Numbers II
- LeetCode 66 - Plus One
- LeetCode 67 - Add Binary
- LeetCode 415 - Add Strings
- LeetCode 21 - Merge Two Sorted Lists
- LeetCode 206 - Reverse Linked List
- LeetCode 82 - Remove Duplicates from Sorted List II

---

## Progress Tracker

Challenge: 100 Days of Code
Day: 94/100
Problem: Add Two Numbers
Problem Number: 2
Language: Java
Difficulty: Medium
Approach: Dummy Node + Simultaneous Traversal + Carry
Time Complexity: O(max(M,N))
Auxiliary Space: O(1)
Output Space: O(max(M,N))
Learning Status: Completed
Days Remaining: 6

Keep Learning. Keep Coding. Keep Improving.
