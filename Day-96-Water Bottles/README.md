# 🚀 Day 96 – Water Bottles (1518)

## 1. Problem Information

- Problem: Water Bottles
- Platform: LeetCode
- Problem Number: 1518
- Difficulty: Easy
- Language: Java
- Topics: Mathematics, Simulation, Loops,
  Division, Modulus, Complexity Analysis

Problem Link:
https://leetcode.com/problems/water-bottles/

---

## 2. Problem Statement

You are given numBottles full water bottles.

You can exchange numExchange empty bottles
for one full water bottle.

Drinking a full water bottle turns it into
an empty bottle.

Return the maximum number of water bottles
you can drink.

---

## 3. Examples

Example 1:

Input:
numBottles = 9
numExchange = 3

Output:
13

Explanation:
Initially drink 9 bottles.
Exchange 9 empty bottles for 3 full bottles.
Drink those 3 bottles.
Exchange 3 empty bottles for 1 full bottle.
Drink that bottle.

Total = 9 + 3 + 1 = 13

Example 2:

Input:
numBottles = 15
numExchange = 4

Output:
19

Total = 15 + 3 + 1 = 19

---

## 4. Constraints

- 1 <= numBottles <= 100
- 2 <= numExchange <= 100

---

## 5. Understanding the Problem

We need to maintain two important values:

1. Total bottles consumed.
2. Currently available empty bottles.

Initially, we drink all available full bottles.

Therefore:

total = numBottles
empty = numBottles

We continue exchanging empty bottles until
we do not have enough bottles for another exchange.

---

## 6. Ask Yourself Technique

Q. What do we need to calculate?

The maximum number of water bottles consumed.

Q. Why do we need two variables?

Because total consumed bottles and currently
available empty bottles represent different things.

Q. When can we exchange bottles?

When empty >= numExchange.

Q. How many new full bottles can we receive?

full = empty / numExchange

Q. How many empty bottles remain after exchange?

remaining = empty % numExchange

Q. What happens after drinking the new bottles?

They become empty bottles again.

Q. How do we update available empty bottles?

empty = remaining + full

Q. When should we stop?

When empty < numExchange.

---

## 7. Division and Modulus

Suppose:

empty = 15
numExchange = 4

Integer division:

15 / 4 = 3

We receive 3 full bottles.

Modulus:

15 % 4 = 3

We have 3 unused empty bottles.

After drinking the new full bottles:

empty = 3 + 3
empty = 6

Division gives complete groups.
Modulus gives the remaining elements.

---

## 8. Approach – Batch Simulation

Instead of exchanging bottles one by one,
perform all currently possible exchanges
in a single iteration.

This reduces the number of iterations.

Steps:

1. Initialize total with numBottles.
2. Initialize empty with numBottles.
3. Check whether exchange is possible.
4. Calculate new full bottles using division.
5. Calculate remaining bottles using modulus.
6. Add full bottles to total.
7. Update empty bottles.
8. Repeat until exchange is impossible.
9. Return total.

---

## 9. Java Solution

```java
class Solution {
    public int numWaterBottles(int numBottles,
                               int numExchange) {

        int total = numBottles;
        int empty = numBottles;

        while (empty >= numExchange) {

            int full = empty / numExchange;
            int remaining = empty % numExchange;

            total += full;
            empty = remaining + full;
        }

        return total;
    }
}
```

---

## 10. Code Explanation

### Initialization

```java
int total = numBottles;
int empty = numBottles;
```

Initially, we drink all full bottles.

Therefore, all initially available bottles
are counted as consumed and become empty.

### Loop Condition

```java
while (empty >= numExchange)
```

Continue only when enough empty bottles
are available for an exchange.

### Calculate Full Bottles

```java
int full = empty / numExchange;
```

Integer division calculates the maximum
number of complete exchange groups.

### Calculate Remaining Bottles

```java
int remaining = empty % numExchange;
```

Modulus calculates the unused empty bottles.

### Update Total

```java
total += full;
```

Add newly consumed bottles to the answer.

### Update Empty Bottles

```java
empty = remaining + full;
```

Combine unused empty bottles with the bottles
that became empty after drinking.

### Return Answer

```java
return total;
```

Return the maximum number of consumed bottles.

---

## 11. Dry Run

Input:

numBottles = 15
numExchange = 4

Initially:

total = 15
empty = 15

| Round | Empty Before | Full | Remaining | Empty After | Total |
|-------|--------------|------|-----------|-------------|-------|
| 1     | 15           | 3    | 3         | 6           | 18    |
| 2     | 6            | 1    | 2         | 3           | 19    |

Now:

empty = 3
numExchange = 4

3 >= 4 is false.

Loop terminates.

Output: 19

---

## 12. Visual Representation

Initially:

15 empty bottles
Total consumed = 15

        |
        | Exchange 12 empty bottles
        | Receive and drink 3 full bottles
        v

3 remaining + 3 newly empty = 6
Total consumed = 18

        |
        | Exchange 4 empty bottles
        | Receive and drink 1 full bottle
        v

2 remaining + 1 newly empty = 3
Total consumed = 19

        |
        | 3 < 4
        v

STOP

Final Answer = 19

---

## 13. Why Greater Than or Equal To?

Correct:

```java
while (empty >= numExchange)
```

Incorrect:

```java
while (empty > numExchange)
```

Suppose:

empty = 4
numExchange = 4

We can still exchange 4 empty bottles
for one full bottle.

Using only > would incorrectly stop the loop.

---

## 14. Why Not Use empty > 0?

```java
while (empty > 0)
```

Suppose:

empty = 3
numExchange = 4

full = 3 / 4 = 0
remaining = 3 % 4 = 3

empty = remaining + full
empty = 3 + 0
empty = 3

The value of empty never changes.

The condition remains true.

Result: Infinite loop.

---

## 15. Why Not Use Equality Only?

```java
while (empty == numExchange)
```

Suppose:

empty = 15
numExchange = 4

15 == 4 is false.

However, three exchanges are possible.

Therefore, equality alone is incorrect.

---

## 16. Why Do We Add full to remaining?

Incorrect:

```java
empty = remaining;
```

This ignores the bottles that become empty
after drinking the newly exchanged bottles.

Correct:

```java
empty = remaining + full;
```

Both types of empty bottles can be used
for future exchanges.

---

## 17. Why Does the Loop Terminate?

Every individual exchange consumes
numExchange empty bottles and eventually
returns one empty bottle.

Net reduction:

numExchange - 1

Since numExchange >= 2,
the net reduction is always positive.

Therefore, the number of empty bottles
strictly decreases whenever the loop executes.

Eventually, empty becomes smaller than
numExchange, and the loop terminates.

---

## 18. Correctness Explanation

Initially, all available full bottles
are consumed and counted.

During every iteration:

- All currently possible exchanges are performed.
- Every newly received bottle is consumed.
- Every unused or newly generated empty bottle
  is preserved for future exchanges.

No valid exchange opportunity is lost.

When the loop terminates, there are not
enough empty bottles for another exchange.

Therefore, total contains the maximum
number of bottles that can be consumed.

---

## 19. Time Complexity

Worst-case time complexity: O(log N)

Where N = numBottles.

Initially, I thought the complexity was O(N)
because the solution contains a while loop.

However, the number of empty bottles
decreases geometrically in batch simulation.

Example:

numBottles = 100
numExchange = 2

100 -> 50 -> 25 -> 13 -> 7 -> 4 -> 2 -> 1

Only 7 iterations are required.

For any valid exchange rate, each iteration
reduces the current number of empty bottles
by at least one-third.

Therefore, the worst-case number of
iterations grows logarithmically.

Best-case time complexity: O(1)

This occurs when numBottles < numExchange,
because no exchange is possible.

---

## 20. Space Complexity

Auxiliary Space: O(1)

We use only a fixed number of integer variables:

- total
- empty
- full
- remaining

No arrays, collections, recursion,
or additional data structures are required.

---

## 21. Linear vs Logarithmic Complexity

O(N):

100 -> 99 -> 98 -> 97 -> ...

The problem size decreases by one.

O(log N):

100 -> 50 -> 25 -> 13 -> ...

The problem size decreases geometrically.

Important:

The presence of a while loop does not
automatically mean O(N).

Always analyze how the loop variable changes.

---

## 22. Edge Cases

| numBottles | numExchange | Expected Output |
|------------|-------------|-----------------|
| 9          | 3           | 13              |
| 15         | 4           | 19              |
| 5          | 5           | 6               |
| 3          | 5           | 3               |
| 1          | 2           | 1               |
| 2          | 2           | 3               |
| 100        | 2           | 199             |
| 100        | 100         | 101             |

Important edge cases:

- No exchange possible.
- Exactly enough empty bottles.
- Minimum number of bottles.
- Minimum exchange rate.
- Multiple exchange rounds.
- Maximum valid input.

---

## 23. Common Mistakes

Mistake 1:
Using > instead of >=.

Mistake 2:
Using empty > 0 as the loop condition.

Mistake 3:
Confusing division with modulus.

Mistake 4:
Ignoring newly generated empty bottles.

Mistake 5:
Initializing total with zero without
counting the initially consumed bottles.

Mistake 6:
Assuming every while loop has O(N) complexity.

Mistake 7:
Confusing bottles given and bottles returned
with the net reduction in empty bottles.

---

## 24. 5W1H Technique

WHAT?

A mathematical simulation problem that
calculates the maximum number of consumable
water bottles.

WHY?

Because exchanging empty bottles creates
additional full bottles that can be consumed.

WHEN?

An exchange is possible whenever the available
empty bottles are at least numExchange.

WHERE?

Similar logic can be applied to recycling,
reward points, resource exchange,
and inventory management systems.

WHO?

A consumer exchanges empty bottles
with a shopkeeper.

HOW?

Use integer division, modulus,
and iterative batch simulation.

---

## 25. Real-World Applications

### Bottle Recycling

Customers exchange used bottles for new ones.

### Reward Points

Customers redeem accumulated points
for rewards that may generate additional points.

### Resource Management

Available resources are converted into
new usable resources.

### Game Development

Players exchange collected items for
new items that can generate further resources.

### Inventory Management

Track remaining and newly generated inventory
after repeated exchange operations.

These are conceptual applications of
similar resource-conversion logic.

---

## 26. Interview Questions and Answers

Q1. Which approach is used?

Batch simulation using mathematical operations.

Q2. Why use integer division?

To calculate the number of complete
exchange groups.

Q3. Why use modulus?

To calculate unused empty bottles.

Q4. Why initialize total with numBottles?

Because all initially available full bottles
can be consumed.

Q5. Why initialize empty with numBottles?

Because drinking those bottles makes them empty.

Q6. Why use a while loop?

The number of exchange rounds is not
known in advance.

Q7. Why use >= instead of >?

An exchange is possible even when the number
of empty bottles equals numExchange.

Q8. Can empty > 0 cause an infinite loop?

Yes. When empty is positive but smaller
than numExchange, no progress occurs.

Q9. Why update empty with remaining + full?

Newly consumed bottles also become empty.

Q10. What is the worst-case time complexity?

O(log N).

Q11. Why is it not O(N)?

The available empty bottles decrease
geometrically rather than one by one.

Q12. What is the auxiliary space complexity?

O(1).

Q13. Are any additional data structures required?

No.

Q14. What happens if numBottles < numExchange?

Return numBottles because no exchange
is possible.

Q15. What happens if numBottles == numExchange?

One additional bottle can be consumed.

Q16. What is the net reduction per exchange?

numExchange - 1 empty bottles.

Q17. Why does numExchange have a minimum value of 2?

If numExchange were 1, every empty bottle
could produce another full bottle indefinitely.

Q18. Does the solution modify the input parameters?

No. It updates local variables.

Q19. Can we solve the problem using recursion?

Yes, but recursion would introduce
unnecessary call-stack space.

Q20. Can we exchange bottles individually?

Yes, but batch simulation reduces
the number of iterations.

Q21. What is the best-case time complexity?

O(1), when no exchange is possible.

Q22. Does integer division round up?

No. For positive integers, Java integer
division discards the fractional part.

Q23. Can an exchange happen with zero full bottles?

No. The loop condition prevents such a round.

Q24. Can we optimize the solution further?

Yes. A mathematical formula can solve
the problem in O(1) time.

The complete formula derivation is
reserved for future revision.

Q25. What is the most important learning?

Analyze how the problem size changes
instead of deciding complexity only
by looking at the loop structure.

---

## 27. Tricky Java Output Questions

Question 1:

```java
System.out.println(15 / 4);
System.out.println(15 % 4);
```

Output:

3
3

Reason:

Integer division gives the quotient.
Modulus gives the remainder.

Question 2:

```java
System.out.println(3 / 4);
System.out.println(3 % 4);
```

Output:

0
3

Reason:

There are no complete groups of four.

Question 3:

```java
int empty = 15;
int full = empty / 4;
int remaining = empty % 4;

empty = remaining + full;

System.out.println(empty);
```

Output:

6

Question 4:

```java
int empty = 4;

System.out.println(empty > 4);
System.out.println(empty >= 4);
```

Output:

false
true

Question 5:

```java
int empty = 3;

while (empty > 0) {
    int full = empty / 4;
    empty = empty % 4 + full;
}
```

Result:

Infinite loop.

The value of empty remains 3.

---

## 28. Interview-Ready Explanation

I solved this problem using a mathematical
batch simulation approach.

Initially, I count all available bottles
as consumed and empty.

Then, while enough empty bottles are
available for an exchange, I use integer
division to calculate the number of new
full bottles and modulus to calculate
the remaining empty bottles.

After drinking the new bottles, I add
them to the total and update the number
of available empty bottles.

The worst-case time complexity is O(log N)
because the number of empty bottles
decreases geometrically.

The auxiliary space complexity is O(1)
because I use only a fixed number of variables.

---

## 29. Quick Revision

total = numBottles
empty = numBottles

Exchange condition:
empty >= numExchange

Full bottles:
empty / numExchange

Remaining bottles:
empty % numExchange

Update total:
total += full

Update empty:
empty = remaining + full

Net reduction per individual exchange:
numExchange - 1

Time: O(log N)
Auxiliary Space: O(1)

---

## 30. Key Learnings

- Integer division and modulus
- Mathematical problem solving
- Batch simulation
- Loop condition analysis
- Infinite loop prevention
- Resource tracking
- Geometric reduction
- Time and space complexity
- Independent Java coding
- Edge case analysis

---

## 31. Related LeetCode Problems

- 2582. Pass the Pillow
- 441. Arranging Coins
- 258. Add Digits
- 1342. Number of Steps to Reduce a Number to Zero
- 3100. Water Bottles II

---

## 32. Progress Tracker

Day: 96/100
Problems studied today: 1
Days remaining: 4
Progress: 96%

#100DaysOfCode
#Java
#DSA
#LeetCode
#Mathematics
#ProblemSolving

Author: Bharat Singh Panwar
