# Day 82 – Arranging Coins

## Problem Information

- LeetCode Problem: 441
- Difficulty: Easy
- Language: Java
- Topics: Mathematics, Loops, Simulation

## Problem Link

https://leetcode.com/problems/arranging-coins/

---

## Problem Statement

Given n coins, construct a staircase where
the ith row contains exactly i coins.

Return the total number of complete rows
that can be constructed.

Incomplete rows should not be counted.

---

## Examples

### Example 1

Input: n = 5

Row 1: 1 coin
Row 2: 2 coins
Row 3: 2 coins (Incomplete)

Output: 2

### Example 2

Input: n = 8

Row 1: 1 coin
Row 2: 2 coins
Row 3: 3 coins
Row 4: 2 coins (Incomplete)

Output: 3

### Example 3

Input: n = 10

Row 1: 1 coin
Row 2: 2 coins
Row 3: 3 coins
Row 4: 4 coins

Output: 4

---

## Constraints

- 1 <= n <= 2^31 - 1

---

## Approach: Iterative Coin Subtraction

### Intuition

Every subsequent row requires one more coin
than the previous row.

Instead of constructing the actual staircase,
we can simulate the process by subtracting
the required coins from the available coins.

Continue until there are insufficient coins
to complete the next row.

---


##  Solution

```java
class Solution {
    public int arrangeCoins(int n) {

        int count = 1;

        while(n >= count){

            n-= count;
            count++;
        }

        return count-1;
    }
}
```

---

## Detailed Dry Run

Input: n = 8

Initially:

n = 8
count = 1

### Iteration 1

Condition:

8 >= 1 -> true

n = 8 - 1 = 7

count = 2

Completed rows = 1

### Iteration 2

Condition:

7 >= 2 -> true

n = 7 - 2 = 5

count = 3

Completed rows = 2

### Iteration 3

Condition:

5 >= 3 -> true

n = 5 - 3 = 2

count = 4

Completed rows = 3

### Iteration 4

Condition:

2 >= 4 -> false

Loop terminates.

Return count - 1

= 4 - 1

= 3

Final Output: 3

---

## Dry Run Table

| Iteration | Remaining Coins Before | Required Coins | Remaining Coins After | Updated Count |
|-----------|------------------------|----------------|-----------------------|---------------|
| 1 | 8 | 1 | 7 | 2 |
| 2 | 7 | 2 | 5 | 3 |
| 3 | 5 | 3 | 2 | 4 |
| Stop | 2 | 4 | 2 | 4 |

Completed Rows = 4 - 1 = 3

Remaining Coins = 2

---

## Staircase Visualization

Input: n = 8

```text
Row 1: O
Row 2: O O
Row 3: O O O
Row 4: O O _ _
```

Complete rows: 3

Incomplete rows: 1

Output: 3

---

## Mathematical Concept

### Sum of Natural Numbers

The total number of coins required to
construct k complete rows is:

S = 1 + 2 + 3 + ... + k

S = k(k + 1) / 2

For example:

1 row  = 1 coin
2 rows = 3 coins
3 rows = 6 coins
4 rows = 10 coins
5 rows = 15 coins

These numbers are known as triangular numbers.

---

## Complexity Analysis

### Time Complexity: O(sqrt(n))

The algorithm subtracts an increasing
number of coins in each iteration.

1, 2, 3, 4, ..., k

The total number of coins consumed is:

k(k + 1) / 2

For k complete rows:

k(k + 1) / 2 <= n

The number of iterations grows approximately
as the square root of n.

Therefore:

Time Complexity = O(sqrt(n))

### Auxiliary Space Complexity: O(1)

The algorithm uses only a fixed number
of integer variables.

No additional arrays, collections or
recursive stack memory are required.

---

## Edge Cases

| Input | Expected Output | Remaining Coins |
|-------|-----------------|-----------------|
| 1 | 1 | 0 |
| 2 | 1 | 1 |
| 3 | 2 | 0 |
| 4 | 2 | 1 |
| 5 | 2 | 2 |
| 6 | 3 | 0 |
| 8 | 3 | 2 |
| 10 | 4 | 0 |
| 15 | 5 | 0 |
| 100 | 13 | 9 |
| 2147483647 | 65535 | 32767 |

---

## Important Interview Questions

### Q1. Why do we use a while loop instead of if?

A while loop repeatedly executes the
operation until the condition becomes false.

An if statement executes only once.

### Q2. Why initialize count with 1?

Because the first row requires one coin.

### Q3. Why use >= instead of >?

Because a row can be completed when the
remaining coins exactly equal the required coins.

### Q4. Why return count - 1?

Because count represents the next row
to be constructed, not the number of
completed rows.

### Q5. What is an off-by-one error?

An off-by-one error occurs when a calculation
or loop result is incorrect by one.

Returning count instead of count - 1
is an example.

### Q6. Why is time complexity O(sqrt(n))?

Because the number of coins consumed
increases with every iteration.

The total consumption grows quadratically
with the number of completed rows.

### Q7. Why is space complexity O(1)?

Because only a fixed number of variables
are required.

### Q8. Can integer overflow occur in this solution?

Not under the given constraints.

The algorithm subtracts coins instead of
multiplying large integer values.

### Q9. What is a triangular number?

A number that can be represented as the
sum of the first k natural numbers.

Examples:

1, 3, 6, 10, 15, 21

Formula:

k(k + 1) / 2

### Q10. What happens to incomplete rows?

They are not counted in the final result.

The loop terminates when the remaining
coins are insufficient for the next row.

### Q11. Does modifying n affect the caller's variable?

No.

Java passes primitive values by value.

The method receives a copy of n.

### Q12. Is this a simulation-based approach?

Yes.

The algorithm simulates the construction
of each staircase row without creating
an actual staircase.

---

## Concepts Learned

- While loop
- Conditional statements
- Mathematical simulation
- Increment operator
- Compound assignment operator
- Sum of natural numbers
- Triangular numbers
- Off-by-one errors
- Edge case handling
- Java pass-by-value
- Time complexity analysis
- Constant auxiliary space

---



## Quick Revision

Initialize:

count = 1

Condition:

n >= count

Subtract coins:

n -= count

Move to next row:

count++

Return completed rows:

count - 1

Time Complexity: O(sqrt(n))

Auxiliary Space Complexity: O(1)

---

## Key Takeaway

Understanding loop conditions, mathematical
patterns and variable initialization helps
prevent logical and off-by-one errors.

This problem demonstrates how mathematical
simulation can solve a problem without
requiring additional data structures.

---

## Progress

Day: 82/100

Language: Java

Difficulty: Easy

Approach: Iterative Coin Subtraction

Remaining Days: 18

GitHub:
https://github.com/Bharat-Singh97/JAVA-WorkSpace
