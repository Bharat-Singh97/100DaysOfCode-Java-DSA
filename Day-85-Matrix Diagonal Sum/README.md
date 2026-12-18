# Day 85 – Matrix Diagonal Sum

## Problem Information

- LeetCode Problem: 1572
- Difficulty: Easy
- Language: Java
- Topics: 2D Array, Matrix, Mathematics
- Approach: Optimized Single Loop Traversal

## Problem Link

https://leetcode.com/problems/matrix-diagonal-sum/

---

## Problem Statement

Given a square matrix mat, return the sum
of its primary and secondary diagonal elements.

Include all elements belonging to the
primary diagonal and secondary diagonal.

If an element belongs to both diagonals,
it must be counted only once.

---

## Examples

### Example 1

Input:

mat = [
    [1, 2, 3],
    [4, 5, 6],
    [7, 8, 9]
]

Primary Diagonal:

1 + 5 + 9 = 15

Secondary Diagonal:

3 + 5 + 7 = 15

Common Middle Element = 5

Output:

25

Explanation:

15 + 15 - 5 = 25

### Example 2

Input:

mat = [
    [1, 1, 1, 1],
    [1, 1, 1, 1],
    [1, 1, 1, 1],
    [1, 1, 1, 1]
]

Output:

8

Explanation:

There are four primary diagonal elements
and four secondary diagonal elements.

Since the matrix size is even, there
is no common diagonal element.

### Example 3

Input:

mat = [[5]]

Output:

5

Explanation:

The only element belongs to both diagonals,
but it must be counted only once.

---

## Constraints

- n == mat.length == mat[i].length
- 1 <= n <= 100
- 1 <= mat[i][j] <= 100

---

## Understanding Matrix Diagonals

Consider the following matrix:

```text
        j=0  j=1  j=2

i=0      1    2    3
i=1      4    5    6
i=2      7    8    9
```

### Primary Diagonal

The primary diagonal starts from the
top-left corner and ends at the
bottom-right corner.

```text
[1]   2    3
 4   [5]   6
 7    8   [9]
```

Primary diagonal indices:

(0,0)
(1,1)
(2,2)

Mathematical condition:

i == j

Therefore:

```java
mat[i][i]
```

### Secondary Diagonal

The secondary diagonal starts from the
top-right corner and ends at the
bottom-left corner.

```text
 1    2   [3]
 4   [5]   6
[7]   8    9
```

Secondary diagonal indices:

(0,2)
(1,1)
(2,0)

Mathematical condition:

i + j = n - 1

Rearranging:

j = n - 1 - i

Therefore:

```java
mat[i][n - 1 - i]
```

---

## Why Do We Need to Handle the Middle Element?

Consider a 3 x 3 matrix:

```text
[P]   2   [S]
 4   [C]   6
[S]   8   [P]
```

P = Primary diagonal
S = Secondary diagonal
C = Common diagonal element

The middle element belongs to both
primary and secondary diagonals.

If we add both diagonals without
checking their indices, the middle
element will be counted twice.

To prevent this, we compare:

```java
if(i != n - 1 - i)
```

If both column indices are equal,
we skip the secondary diagonal element.

---

## Approach 1: Brute Force Using Nested Loops

### Intuition

Traverse every element of the matrix.

For each element, check whether it
belongs to either diagonal.

Primary diagonal condition:

i == j

Secondary diagonal condition:

i + j == n - 1

Using the logical OR operator ensures
that a common diagonal element is
added only once.

### Java Solution

```java
class Solution {
    public int diagonalSum(int[][] mat) {

        int sum = 0;
        int n = mat.length;

        for(int i = 0; i < n; i++){

            for(int j = 0; j < n; j++){

                if(i == j || i + j == n - 1){
                    sum += mat[i][j];
                }
            }
        }

        return sum;
    }
}
```

### Complexity Analysis

Time Complexity: O(n²)

Both loops execute n times.

Every matrix position is examined,
including non-diagonal positions.

Auxiliary Space Complexity: O(1)

Only a fixed number of variables
are required.

### Drawback

We unnecessarily examine all n²
matrix positions even though only
diagonal elements are required.

---

## Approach 2: Optimized Single Loop — My Solution

### Intuition

We already know the mathematical
relationship between the row and
column indices of diagonal elements.

Therefore, we do not need to traverse
the entire matrix.

For each row i:

Primary diagonal column = i

Secondary diagonal column = n - 1 - i

We can directly access both elements
using a single loop.

---

## My Java Solution

```java
class Solution {
    public int diagonalSum(int[][] mat) {

        int sum = 0;

        for(int i = 0; i < mat.length; i++){

            //Primary Diagonal sum
            sum +=mat[i][i];  //i==j

            //Secondaory Diagonal sum
            if(i != mat.length-1-i) {
                sum += mat[i][mat.length-1-i];
                // i+j = n-1 --> j = n-1-i
            }
        }

        return sum;
    }
}
```

---

## Algorithm

1. Initialize sum = 0.

2. Traverse each row using a single loop.

3. Add the primary diagonal element:

   mat[i][i]

4. Calculate the secondary diagonal index:

   mat.length - 1 - i

5. Check whether the primary and secondary
   diagonal indices are different.

6. If they are different, add the
   secondary diagonal element.

7. Repeat until all rows are processed.

8. Return sum.

---

## Detailed Code Explanation

### Step 1: Initialize Sum

```java
int sum = 0;
```

The variable sum stores the total
of all required diagonal elements.

We initialize it with zero because
zero is the additive identity.

---

### Step 2: Traverse Each Row

```java
for(int i = 0; i < mat.length; i++)
```

mat.length represents the number of rows.

Since the matrix is square, the number
of rows and columns is equal.

The loop executes exactly n times.

---

### Step 3: Add Primary Diagonal

```java
sum += mat[i][i];
```

For the primary diagonal, the row
and column indices are equal.

For a 3 x 3 matrix:

i = 0 -> mat[0][0]
i = 1 -> mat[1][1]
i = 2 -> mat[2][2]

These elements are directly accessed
without using an inner loop.

---

### Step 4: Check for a Common Element

```java
if(i != mat.length - 1 - i)
```

The primary diagonal column is i.

The secondary diagonal column is:

mat.length - 1 - i

If both column indices are equal,
they represent the same matrix position.

The primary diagonal element has
already been added.

Therefore, we skip the secondary
diagonal element in that iteration.

---

### Step 5: Add Secondary Diagonal

```java
sum += mat[i][mat.length - 1 - i];
```

The secondary diagonal follows:

i + j = n - 1

Therefore:

j = n - 1 - i

For a 3 x 3 matrix:

i = 0 -> mat[0][2]
i = 1 -> mat[1][1]
i = 2 -> mat[2][0]

The common middle element is skipped
using the previous condition.

---

### Step 6: Return the Result

```java
return sum;
```

After processing all rows, sum contains
the total of both diagonals without
counting any position twice.

---

## Detailed Dry Run

Input:

```text
1  2  3
4  5  6
7  8  9
```

Initially:

n = 3
sum = 0

### Iteration 1

i = 0

Primary diagonal:

mat[0][0] = 1

sum = 0 + 1 = 1

Secondary diagonal index:

n - 1 - i

= 3 - 1 - 0

= 2

Condition:

0 != 2 -> true

Secondary diagonal:

mat[0][2] = 3

sum = 1 + 3 = 4

---

### Iteration 2

i = 1

Primary diagonal:

mat[1][1] = 5

sum = 4 + 5 = 9

Secondary diagonal index:

3 - 1 - 1 = 1

Condition:

1 != 1 -> false

Both diagonal positions are the same.

Skip the secondary diagonal element.

sum = 9

---

### Iteration 3

i = 2

Primary diagonal:

mat[2][2] = 9

sum = 9 + 9 = 18

Secondary diagonal index:

3 - 1 - 2 = 0

Condition:

2 != 0 -> true

Secondary diagonal:

mat[2][0] = 7

sum = 18 + 7 = 25

Loop terminates.

Final Output: 25

---

## Dry Run Table

| i | Primary Element | Secondary Index | Condition | Secondary Element | Sum |
|---|-----------------|-----------------|-----------|-------------------|-----|
| 0 | 1 | 2 | true | 3 | 4 |
| 1 | 5 | 1 | false | Skipped | 9 |
| 2 | 9 | 0 | true | 7 | 25 |

---

## Mathematical Explanation

### When Do Both Diagonals Intersect?

For the primary diagonal:

i = j

For the secondary diagonal:

i + j = n - 1

Substitute j = i:

i + i = n - 1

2i = n - 1

i = (n - 1) / 2

### Odd-Sized Matrix

For n = 5:

i = (5 - 1) / 2

i = 2

Both diagonals intersect at:

mat[2][2]

Therefore, odd-sized square matrices
have one common diagonal element.

### Even-Sized Matrix

For n = 4:

i = (4 - 1) / 2

i = 1.5

Since matrix indices must be integers,
there is no common diagonal element.

---

## Complexity Analysis of My Solution

### Time Complexity: O(n)

The algorithm uses a single loop.

Each iteration directly accesses
at most two matrix elements.

For an even-sized matrix:

Total diagonal elements = 2n

For an odd-sized matrix:

Total diagonal elements = 2n - 1

Therefore:

Time Complexity = O(n)

### Auxiliary Space Complexity: O(1)

The algorithm uses only a fixed
number of integer variables.

No additional arrays, collections
or recursive stack memory are required.

Therefore:

Auxiliary Space Complexity = O(1)

---

## Approach 3: Add Both Diagonals and Subtract the Middle

### Intuition

Instead of checking for the common
element during every iteration,
we can add both diagonals directly.

If the matrix size is odd, subtract
the middle element once after the loop.

The middle element is located at:

mat[n / 2][n / 2]

### Java Solution

```java
class Solution {
    public int diagonalSum(int[][] mat) {

        int sum = 0;
        int n = mat.length;

        for(int i = 0; i < n; i++){

            sum += mat[i][i];
            sum += mat[i][n - 1 - i];
        }

        if(n % 2 != 0){
            sum -= mat[n / 2][n / 2];
        }

        return sum;
    }
}
```

### Dry Run

Input:

```text
1  2  3
4  5  6
7  8  9
```

i = 0:

sum = 0 + 1 + 3 = 4

i = 1:

sum = 4 + 5 + 5 = 14

i = 2:

sum = 14 + 9 + 7 = 30

Since n = 3 is odd:

Middle element = mat[1][1] = 5

sum = 30 - 5 = 25

Output: 25

### Complexity

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

### Advantage

The condition for handling the middle
element is checked only once after
the loop.

However, both optimized approaches
have the same asymptotic complexity.

---

## Approach Comparison

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| Brute Force | O(n²) | O(1) |
| My Optimized Solution | O(n) | O(1) |
| Middle Element Subtraction | O(n) | O(1) |

For a 100 x 100 matrix:

Brute force examines 10,000 positions.

The optimized solutions directly
access 200 diagonal elements.

For odd-sized matrices, my solution
avoids accessing the middle element
a second time.

---

## Edge Cases

| Input | Expected Output | Explanation |
|-------|-----------------|-------------|
| [[5]] | 5 | Single common element |
| [[1,2],[3,4]] | 10 | Even-sized matrix |
| [[1,2,3],[4,5,6],[7,8,9]] | 25 | Odd-sized matrix |
| 3 x 3 matrix of ones | 5 | Middle counted once |
| 4 x 4 matrix of ones | 8 | No common element |
| 5 x 5 matrix of ones | 9 | Middle counted once |
| 100 x 100 matrix of 100s | 20000 | Maximum possible sum |

---

## Important Interview Questions

### Q1. What is a primary diagonal?

The primary diagonal consists of
elements whose row and column
indices are equal.

Condition:

i == j

### Q2. What is a secondary diagonal?

The secondary diagonal consists
of elements whose row and column
indices add up to n - 1.

Condition:

i + j == n - 1

### Q3. Why do we subtract 1 from n?

Java arrays use zero-based indexing.

For n elements, valid indices range
from 0 to n - 1.

### Q4. Why use mat[i][i]?

Because every primary diagonal
element has equal row and column
indices.

### Q5. Why use mat[i][n-1-i]?

The secondary diagonal follows:

i + j = n - 1

Rearranging gives:

j = n - 1 - i

### Q6. Why do we compare the indices?

We need to determine whether both
diagonals represent the same position.

Different positions may contain
identical values.

Therefore, comparing values would
produce incorrect results.

### Q7. Why check i != n-1-i?

This prevents adding the common
middle element twice.

### Q8. What happens if we remove the condition?

For an odd-sized matrix, the middle
element will be counted twice.

For an even-sized matrix, the result
will remain correct because there
is no common diagonal position.

### Q9. Why do odd-sized matrices have
a common diagonal element?

Because the equation:

2i = n - 1

produces an integer index when n is odd.

### Q10. Why don't even-sized matrices have
a common diagonal element?

When n is even, (n - 1) / 2 is not
an integer mathematically.

Therefore, the diagonals do not
share any matrix position.

### Q11. Can we solve this using nested loops?

Yes.

We can examine every matrix position
and check:

i == j || i + j == n - 1

However, this requires O(n²) time.

### Q12. Why use the OR operator in brute force?

An element should be included if it
belongs to either diagonal.

Even when both conditions are true,
the if block executes only once.

### Q13. What happens if we use AND instead of OR?

Only elements belonging to both
diagonals will be added.

This would exclude all other
diagonal elements.

### Q14. Can we remove the condition inside
the optimized loop?

Yes.

Add both diagonals and subtract the
middle element once if n is odd.

### Q15. Why use n / 2 to find the middle?

For an odd-sized matrix, Java integer
division gives the middle index.

For n = 5:

5 / 2 = 2

Therefore, the middle element is:

mat[2][2]

### Q16. Why is the time complexity O(n)?

We directly access diagonal elements
using mathematical index relationships.

We do not traverse all n² elements.

### Q17. Can we achieve O(1) time complexity?

Not for an arbitrary matrix.

We must read all required diagonal
elements to calculate their sum.

Therefore, O(n) is asymptotically optimal.

### Q18. Why is auxiliary space O(1)?

Only a fixed number of variables
are used regardless of matrix size.

### Q19. Does the solution modify the matrix?

No.

The solution only reads matrix
elements and calculates their sum.

### Q20. Does this solution work for
rectangular matrices?

The problem guarantees a square matrix.

The current diagonal formulas assume
that the number of rows and columns
is equal.

Rectangular matrices require an
explicit definition of the diagonals
and adjusted index calculations.

### Q21. Can integer overflow occur?

Not under the given constraints.

Maximum matrix size = 100

Maximum element value = 100

Maximum possible diagonal sum:

2 x 100 x 100 = 20000

This is safely within the int range.

### Q22. Can we use an enhanced for loop?

Yes, but we would need an additional
index variable to access the correct
diagonal positions.

A traditional for loop is simpler
for index-based matrix problems.

### Q23. Why initialize sum with zero?

Zero is the additive identity.

Adding zero does not change
the calculated result.

### Q24. What is the difference between
my approach and middle element subtraction?

My approach avoids adding the common
element twice.

The subtraction approach adds it
twice and removes one occurrence later.

Both approaches require O(n) time
and O(1) auxiliary space.

### Q25. What is the main optimization?

Using mathematical relationships
to directly access the required
elements instead of examining
every matrix position.

---

## Real-Life Applications

Diagonal-based matrix processing
can be useful in:

- Image processing
- Linear algebra
- Matrix trace calculations
- Grid-based games
- Pattern recognition
- Scientific computing
- Matrix transformations
- Numerical computations

---

## Concepts Learned

- Two-dimensional arrays
- Square matrices
- Primary diagonal
- Secondary diagonal
- Zero-based indexing
- Mathematical equations
- Index manipulation
- Single loop traversal
- Nested loops
- Logical OR operator
- Conditional statements
- Integer division
- Modulo operator
- Odd and even dimensions
- Duplicate position handling
- Algorithm optimization
- Time and space complexity

---

## Common Mistakes to Avoid

1. Using n - i instead of n - 1 - i.

2. Counting the middle element twice.

3. Comparing element values instead
   of comparing matrix indices.

4. Assuming all matrix problems
   require nested loops.

5. Using AND instead of OR in
   the brute-force approach.

6. Subtracting the middle element
   even when the matrix size is even.

7. Confusing primary and secondary
   diagonal formulas.

8. Assuming the same formulas work
   unchanged for rectangular matrices.

9. Incorrectly reporting O(n²)
   complexity for a single-loop solution.

---

## Quick Revision

Primary diagonal:

i == j

mat[i][i]

Secondary diagonal:

i + j == n - 1

j = n - 1 - i

mat[i][n - 1 - i]

Common element condition:

i == n - 1 - i

Avoid duplicate:

if(i != n - 1 - i)

Middle element:

mat[n / 2][n / 2]

Odd-sized matrix:

2n - 1 unique diagonal elements

Even-sized matrix:

2n unique diagonal elements

Optimal Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

---

## Key Takeaway

Understanding mathematical relationships
between matrix indices can eliminate
unnecessary traversal.

Instead of examining every element
using nested loops, we can directly
access the required diagonal elements.

This reduces the time complexity
from O(n²) to O(n) while maintaining
constant auxiliary space.

Always understand the mathematical
pattern before implementing an algorithm.

---

## Related Problems for Future Practice

- LeetCode 54 – Spiral Matrix (Completed Day 84)
- LeetCode 59 – Spiral Matrix II
- LeetCode 867 – Transpose Matrix
- LeetCode 48 – Rotate Image
- LeetCode 73 – Set Matrix Zeroes
- LeetCode 498 – Diagonal Traverse
- LeetCode 766 – Toeplitz Matrix
- LeetCode 2639 – Find the Width of Columns of a Grid

---

## Progress

Day: 85/100

Language: Java

Difficulty: Easy

Approach: Optimized Single Loop Traversal

Remaining Days: 15

GitHub:

https://github.com/Bharat-Singh97/JAVA-WorkSpace
