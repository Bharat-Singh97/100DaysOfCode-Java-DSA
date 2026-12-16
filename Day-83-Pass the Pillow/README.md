# Day 83 – Pass the Pillow

## Problem Information

- LeetCode Problem: 2582
- Difficulty: Easy
- Language: Java
- Topics: Mathematics, Simulation, Loops
- Approach: Brute Force

## Problem Link

https://leetcode.com/problems/pass-the-pillow/

---

## Problem Statement

There are n people standing in a line,
numbered from 1 to n.

Initially, the first person holds a pillow.

Every second, the pillow is passed to the
next person in the current direction.

Whenever the pillow reaches either end
of the line, its direction reverses.

Given n and time, return the number of
the person holding the pillow after
the given number of seconds.

---

## Examples

### Example 1

Input: n = 4, time = 5

Movement:

1 → 2 → 3 → 4 → 3 → 2

Output: 2

### Example 2

Input: n = 3, time = 2

Movement:

1 → 2 → 3

Output: 3

### Example 3

Input: n = 4, time = 8

Movement:

1 → 2 → 3 → 4 → 3 → 2 → 1 → 2 → 3

Output: 3

---

## Constraints

- 2 <= n <= 1000
- 1 <= time <= 1000

---

## Approach: Brute Force Using Simulation

### Intuition

Instead of finding the final position
directly using a mathematical formula,
we can simulate the movement of the
pillow every second.

The main challenge is managing both
forward and backward movement.

We can solve this using two variables:

1. position
2. direction

The position variable represents the
person currently holding the pillow.

The direction variable represents the
direction of movement.

direction = 1  -> Forward movement

direction = -1 -> Backward movement

Whenever the pillow reaches an endpoint,
we update the direction accordingly.

---

## Algorithm

1. Initialize position = 1.

2. Initialize direction = 1.

3. Run a loop for time iterations.

4. If position == n:
   Set direction = -1.

5. Else if position == 1:
   Set direction = 1.

6. Update the position:

   position += direction;

7. Return the final position.

---

## Java Solution

```java
class Solution {
    public int passThePillow(int n, int time) {

        int position = 1;
        int direction = 1;

        for (int i = 0; i < time; i++) {

            if (position == n) {
                direction = -1;
            }
            else if (position == 1) {
                direction = 1;
            }

            position += direction;
        }

        return position;
    }
}
```

---

## Code Explanation

### Step 1: Initialize the Position

```java
int position = 1;
```

Initially, the first person holds
the pillow.

Therefore, position is initialized to 1.

### Step 2: Initialize the Direction

```java
int direction = 1;
```

The pillow initially moves from
the first person toward the last person.

Therefore, direction is initialized to 1.

### Step 3: Simulate Every Second

```java
for (int i = 0; i < time; i++)
```

Every iteration represents one second.

If time = 5, the loop executes five times.

### Step 4: Handle the Last Person

```java
if (position == n) {
    direction = -1;
}
```

When the pillow reaches the last person,
it cannot move further forward.

Therefore, the direction becomes -1.

### Step 5: Handle the First Person

```java
else if (position == 1) {
    direction = 1;
}
```

When the pillow returns to the first
person, it cannot move further backward.

Therefore, the direction becomes 1.

### Step 6: Update the Position

```java
position += direction;
```

This is equivalent to:

```java
position = position + direction;
```

When direction = 1:

position = position + 1

When direction = -1:

position = position - 1

This single statement manages both
forward and backward movement.

### Step 7: Return the Result

```java
return position;
```

After completing all iterations,
position contains the number of the
person holding the pillow.

---

## Detailed Dry Run

Input:

n = 4
time = 5

Initially:

position = 1
direction = 1

### Iteration 1

i = 0

position == n -> false
position == 1 -> true

direction = 1

position = 1 + 1 = 2

### Iteration 2

i = 1

position == n -> false
position == 1 -> false

direction remains 1.

position = 2 + 1 = 3

### Iteration 3

i = 2

position == n -> false
position == 1 -> false

direction remains 1.

position = 3 + 1 = 4

### Iteration 4

i = 3

position == n -> true

direction = -1

position = 4 + (-1) = 3

### Iteration 5

i = 4

position == n -> false
position == 1 -> false

direction remains -1.

position = 3 + (-1) = 2

Loop terminates.

Final Output: 2

---

## Dry Run Table

| Time | Position Before | Direction | Position After |
|------|-----------------|-----------|----------------|
| 1 | 1 | +1 | 2 |
| 2 | 2 | +1 | 3 |
| 3 | 3 | +1 | 4 |
| 4 | 4 | -1 | 3 |
| 5 | 3 | -1 | 2 |

---

## Visual Representation

```text
Forward Movement:

1 ---> 2 ---> 3 ---> 4

Backward Movement:

1 <--- 2 <--- 3 <--- 4

Complete Movement:

1 -> 2 -> 3 -> 4 -> 3 -> 2

Final Position = 2
```

---

## Complexity Analysis

### Time Complexity: O(time)

The loop executes once for every second.

Each iteration performs a fixed number
of comparisons and arithmetic operations.

Therefore:

Time Complexity = O(time)

### Auxiliary Space Complexity: O(1)

The algorithm uses a fixed number
of integer variables.

No additional arrays, collections
or recursive stack memory are required.

Therefore:

Auxiliary Space Complexity = O(1)

---

## Edge Cases

| n | time | Expected Output |
|---|------|-----------------|
| 2 | 1 | 2 |
| 2 | 2 | 1 |
| 3 | 2 | 3 |
| 3 | 4 | 1 |
| 4 | 3 | 4 |
| 4 | 5 | 2 |
| 4 | 6 | 1 |
| 4 | 8 | 3 |
| 4 | 13 | 2 |
| 5 | 8 | 1 |
| 1000 | 1000 | 999 |

---

## Important Interview Questions

### Q1. What is simulation in programming?

Simulation means reproducing the behavior
of a process step by step using code.

In this problem, we simulate the movement
of the pillow every second.

### Q2. Why initialize position with 1?

Because the first person initially
holds the pillow.

### Q3. Why initialize direction with 1?

Because the initial movement is from
the first person toward the last person.

### Q4. Why use direction = -1?

Adding -1 decreases the current position
by one, representing backward movement.

### Q5. Why do we need a direction variable?

The direction variable remembers whether
the pillow is moving forward or backward.

It allows us to manage both directions
using a single loop.

### Q6. Why check position == n?

Because n represents the last person.

When the pillow reaches the last person,
the direction must reverse.

### Q7. Why check position == 1?

Because 1 represents the first person.

When the pillow returns to the first
person, it must move forward again.

### Q8. Why use position += direction?

This statement handles both movements.

If direction = 1, position increases.

If direction = -1, position decreases.

### Q9. Why check the boundary before updating
the position?

Checking the boundary first prevents
the position from moving outside
the valid range of 1 to n.

### Q10. Why use a for loop?

Because we know the exact number of
iterations in advance.

The loop must execute time times.

### Q11. Can we use a while loop instead?

Yes.

A while loop can also simulate the
movement by decrementing the remaining
time after every iteration.

### Q12. Why do we return position instead of i?

The variable i represents the number
of loop iterations.

The position variable represents the
person currently holding the pillow.

### Q13. Why is time complexity O(time)?

Because the algorithm performs one
iteration for every second.

### Q14. Why is auxiliary space O(1)?

Because the number of variables does
not increase with the input size.

### Q15. Do we need an array to represent people?

No.

People are numbered sequentially from
1 to n.

We only need the current position
and direction.

### Q16. Can this problem be optimized further?

Yes.

The movement follows a repeating pattern.

A mathematical approach using the
modulo operator can solve this problem
in constant time.

However, this solution focuses only
on the brute-force simulation approach.

---

## Real-Life Examples

The same direction-management concept
can be applied to:

- Elevator movement
- Pendulum movement
- Game character movement
- Bouncing ball simulation
- Robot movement between boundaries
- Animation direction control
- Automatic sliding carousels

---

## Concepts Learned

- Mathematical simulation
- For loop
- Conditional statements
- Direction management
- State management
- Boundary conditions
- Increment and decrement
- Compound assignment operator
- Time complexity
- Auxiliary space complexity

---

## Quick Revision

Initial position:

position = 1

Initial direction:

direction = 1

Last person:

direction = -1

First person:

direction = 1

Update position:

position += direction

Return:

position

Time Complexity: O(time)

Auxiliary Space Complexity: O(1)

---

## Progress

Day: 83/100

Language: Java

Difficulty: Easy

Approach: Brute Force Simulation

Remaining Days: 17

GitHub:

https://github.com/Bharat-Singh97/JAVA-WorkSpace
