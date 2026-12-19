# Day 86 – Search a 2D Matrix II

## Problem Information

- LeetCode Problem: 240
- Difficulty: Medium
- Language: Java
- Topics: Array, Matrix, Binary Search, Divide and Conquer
- Approach: Staircase Search Algorithm

## Problem Link

https://leetcode.com/problems/search-a-2d-matrix-ii/

---

## Problem Statement

Given an m x n integer matrix and a target,
return true if the target exists in the matrix.

Otherwise, return false.

The matrix has the following properties:

1. Integers in each row are sorted in ascending
   order from left to right.

2. Integers in each column are sorted in ascending
   order from top to bottom.

The objective is to search efficiently without
unnecessarily examining every matrix element.

---

## Examples

### Example 1

Input:

matrix = [
    [1,  4,  7, 11, 15],
    [2,  5,  8, 12, 19],
    [3,  6,  9, 16, 22],
    [10, 13, 14, 17, 24],
    [18, 21, 23, 26, 30]
]

target = 5

Output:

true

Explanation:

The target exists at matrix[1][1].

### Example 2

Input:

matrix = [
    [1,  4,  7, 11, 15],
    [2,  5,  8, 12, 19],
    [3,  6,  9, 16, 22],
    [10, 13, 14, 17, 24],
    [18, 21, 23, 26, 30]
]

target = 20

Output:

false

Explanation:

The target does not exist in the matrix.

---

## Constraints

- m == matrix.length
- n == matrix[i].length
- 1 <= m, n <= 300
- -10^9 <= matrix[i][j] <= 10^9
- Each row is sorted in ascending order.
- Each column is sorted in ascending order.
- -10^9 <= target <= 10^9

---

## Understanding the Sorted Matrix

Consider the following matrix:

```text
       C0  C1  C2  C3  C4

R0      1   4   7  11  15
R1      2   5   8  12  19
R2      3   6   9  16  22
R3     10  13  14  17  24
R4     18  21  23  26  30
```

Every row is sorted:

1 <= 4 <= 7 <= 11 <= 15

Every column is also sorted:

1 <= 2 <= 3 <= 10 <= 18

However, the entire matrix is not necessarily
sorted when flattened row by row.

This property makes Staircase Search suitable
for this problem.

---

## Approach 1: Brute Force

### Intuition

Traverse every element using two nested loops.

Compare each element with the target.

If the target is found, return true.

Otherwise, return false after examining
the entire matrix.

### Java Solution

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        for(int i = 0; i < matrix.length; i++){

            for(int j = 0; j < matrix[i].length; j++){

                if(matrix[i][j] == target){
                    return true;
                }
            }
        }

        return false;
    }
}
```

### Complexity Analysis

Time Complexity: O(M x N)

In the worst case, every element of the
matrix must be examined.

Auxiliary Space Complexity: O(1)

Only a fixed number of loop variables
are required.

### Drawback

This approach does not utilize the sorted
properties of the rows and columns.

It performs unnecessary comparisons.

---

## Approach 2: Row-Wise Binary Search

### Intuition

Since every row is individually sorted,
we can apply binary search to each row.

Binary search repeatedly eliminates half
of the remaining search space in a row.

### Java Solution

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        for(int i = 0; i < matrix.length; i++){

            int low = 0;
            int high = matrix[i].length - 1;

            while(low <= high){

                int mid = low + (high - low) / 2;

                if(matrix[i][mid] == target){
                    return true;
                }
                else if(matrix[i][mid] < target){
                    low = mid + 1;
                }
                else{
                    high = mid - 1;
                }
            }
        }

        return false;
    }
}
```

### Complexity Analysis

Time Complexity: O(M x log(N + 1))

Binary search is performed independently
on each of the M rows.

Auxiliary Space Complexity: O(1)

The iterative binary search uses only
a fixed number of variables.

### Advantage

It is generally more efficient than
checking every matrix element.

### Limitation

It does not fully utilize the sorted
properties of the columns.

---

## Approach 3: Staircase Search — My Solution

### Intuition

Instead of examining every element or
performing binary search on every row,
we can eliminate an entire row or column
after each unsuccessful comparison.

To achieve this, start from the
bottom-left corner of the matrix.

At this position:

- Elements above are smaller or equal.
- Elements to the right are larger or equal.

Therefore, we can decide which direction
to move based on the target.

---

## Why Start from the Bottom-Left Corner?

Consider the following matrix:

```text
 1   4   7  11  15
 2   5   8  12  19
 3   6   9  16  22
10  13  14  17  24
18  21  23  26  30
```

Starting position:

matrix[4][0] = 18

```text
       Smaller or equal
              ↑
              |
              1
              2
              3
             10
            [18] → 21 → 23 → 26 → 30

                    Larger or equal
```

If target < current element:

Move upward.

row--;

If target > current element:

Move right.

col++;

If target == current element:

Return true.

This allows us to reduce the search space
without using nested loops.

---

## My Java Solution

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int row = matrix.length-1, col = 0;

        while(row >= 0 && col < matrix[0].length){

            if(matrix[row][col] == target){
                return true;
            }
            else if(target < matrix[row][col]) {
                row--;
            }
            else {
                col++;
            }
        }

        return false;
    }
}
```

---

## Algorithm

1. Initialize row = matrix.length - 1.

2. Initialize col = 0.

3. Continue while:

   row >= 0 && col < matrix[0].length

4. Compare matrix[row][col] with target.

5. If both values are equal:

   Return true.

6. If target is smaller than the current element:

   Eliminate the current row.

   row--;

7. Otherwise:

   Eliminate the current column.

   col++;

8. Repeat until the target is found or
   the boundaries are crossed.

9. Return false if the target is not found.

---

## Detailed Code Explanation

### Step 1: Initialize the Starting Position

```java
int row = matrix.length-1, col = 0;
```

matrix.length represents the number of rows.

Since Java uses zero-based indexing,
the last row index is matrix.length - 1.

The first column index is 0.

Therefore, this initialization places us
at the bottom-left corner.

---

### Step 2: Validate the Boundaries

```java
while(row >= 0 && col < matrix[0].length)
```

The row index must not become negative.

The column index must remain smaller
than the total number of columns.

Both conditions must be true.

If either boundary is crossed,
the remaining search space becomes empty.

---

### Step 3: Check Whether the Target Exists

```java
if(matrix[row][col] == target){
    return true;
}
```

If the current element matches the target,
we have successfully found the required value.

There is no need to continue searching.

The method immediately returns true.

---

### Step 4: Eliminate the Current Row

```java
else if(target < matrix[row][col]){
    row--;
}
```

Suppose:

Current element = 18
Target = 5

Since the row is sorted:

18 <= 21 <= 23 <= 26 <= 30

All remaining elements in the current
row are greater than the target.

Therefore, the target cannot exist
in that part of the row.

We eliminate the current row and move upward.

---

### Step 5: Eliminate the Current Column

```java
else{
    col++;
}
```

Suppose:

Current element = 3
Target = 5

Since the column is sorted:

1 <= 2 <= 3

All remaining elements above the current
element are smaller than the target.

Therefore, the target cannot exist
in that part of the column.

We eliminate the current column
and move toward the right.

---

### Step 6: Return False

```java
return false;
```

If the while loop terminates without
finding the target, all possible
positions have been eliminated.

Therefore, the target does not exist
in the matrix.

---

## Detailed Dry Run — Target Found

Input:

```text
 1   4   7  11  15
 2   5   8  12  19
 3   6   9  16  22
10  13  14  17  24
18  21  23  26  30
```

target = 5

Initially:

row = 4
col = 0

### Iteration 1

matrix[4][0] = 18

5 < 18

The target is smaller.

row--;

row = 3
col = 0

### Iteration 2

matrix[3][0] = 10

5 < 10

The target is smaller.

row--;

row = 2
col = 0

### Iteration 3

matrix[2][0] = 3

5 > 3

The target is larger.

col++;

row = 2
col = 1

### Iteration 4

matrix[2][1] = 6

5 < 6

The target is smaller.

row--;

row = 1
col = 1

### Iteration 5

matrix[1][1] = 5

5 == 5

Target found.

Return true.

---

## Dry Run Table

| Step | Row | Col | Current Element | Comparison | Action |
|------|-----|-----|-----------------|------------|--------|
| 1 | 4 | 0 | 18 | 5 < 18 | row-- |
| 2 | 3 | 0 | 10 | 5 < 10 | row-- |
| 3 | 2 | 0 | 3 | 5 > 3 | col++ |
| 4 | 2 | 1 | 6 | 5 < 6 | row-- |
| 5 | 1 | 1 | 5 | 5 == 5 | Return true |

Search Path:

18 → 10 → 3 → 6 → 5

Final Output:

true

---

## Dry Run — Target Not Found

Target = 20

Starting position:

row = 4
col = 0

| Step | Row | Col | Element | Action |
|------|-----|-----|---------|--------|
| 1 | 4 | 0 | 18 | col++ |
| 2 | 4 | 1 | 21 | row-- |
| 3 | 3 | 1 | 13 | col++ |
| 4 | 3 | 2 | 14 | col++ |
| 5 | 3 | 3 | 17 | col++ |
| 6 | 3 | 4 | 24 | row-- |
| 7 | 2 | 4 | 22 | row-- |
| 8 | 1 | 4 | 19 | col++ |

Now:

row = 1
col = 5

While condition:

row >= 0 && col < 5

true && false

false

The loop terminates.

Final Output:

false

---

## Why Is Staircase Search Correct?

At every iteration, the remaining search
area consists of:

Rows: 0 to row

Columns: col to N - 1

The current element is located at the
bottom-left corner of this remaining area.

### Case 1: Current Element Equals Target

The target exists.

Return true.

### Case 2: Current Element Is Greater Than Target

Every remaining element to its right
is greater than or equal to it.

Therefore, none of those elements
can equal the target.

Eliminating the current row is safe.

### Case 3: Current Element Is Smaller Than Target

Every remaining element above it
is smaller than or equal to it.

Therefore, none of those elements
can equal the target.

Eliminating the current column is safe.

Each operation reduces the search space
without discarding a possible target.

If the search space becomes empty,
the target does not exist.

---

## Complexity Analysis

Let:

M = Number of rows
N = Number of columns

### Time Complexity: O(M + N)

The row index starts at M - 1
and only decreases.

The column index starts at 0
and only increases.

In each unsuccessful iteration,
either one row or one column is eliminated.

Maximum number of examined positions:

M + N - 1

Therefore:

Time Complexity = O(M + N)

### Auxiliary Space Complexity: O(1)

The algorithm uses only two
additional integer variables:

row and col

No additional arrays, collections
or recursion stack are required.

Therefore:

Auxiliary Space Complexity = O(1)

---

## Alternative Approach: Start from Top-Right

Staircase Search can also start
from the top-right corner.

At this position:

- Elements to the left are smaller or equal.
- Elements below are larger or equal.

Therefore:

If target < current element:

col--;

If target > current element:

row++;

### Java Solution

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int row = 0;
        int col = matrix[0].length - 1;

        while(row < matrix.length && col >= 0){

            if(matrix[row][col] == target){
                return true;
            }
            else if(target < matrix[row][col]){
                col--;
            }
            else{
                row++;
            }
        }

        return false;
    }
}
```

### Complexity

Time Complexity: O(M + N)

Auxiliary Space Complexity: O(1)

Both bottom-left and top-right approaches
have the same asymptotic complexity.

---

## Approach Comparison

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| Brute Force | O(M x N) | O(1) |
| Row-Wise Binary Search | O(M x log(N+1)) | O(1) |
| Bottom-Left Staircase Search | O(M + N) | O(1) |
| Top-Right Staircase Search | O(M + N) | O(1) |

For a 100 x 100 matrix:

Brute Force:

Up to 10,000 examined positions.

Row-Wise Binary Search:

Up to 700 examined positions.

Staircase Search:

Up to 199 examined positions.

Staircase Search is particularly efficient
for square or similarly proportioned matrices.

However, binary search may be preferable
for matrices with highly unequal dimensions.

---

## LeetCode 74 vs LeetCode 240

| Feature | LeetCode 74 | LeetCode 240 |
|---------|-------------|--------------|
| Problem | Search a 2D Matrix | Search a 2D Matrix II |
| Rows Sorted | Yes | Yes |
| Columns Sorted | Yes | Yes |
| Next Row Starts Above Previous Row's Last Value | Yes | Not Guaranteed |
| Flattened Matrix Sorted | Yes | Not Necessarily |
| Common Efficient Approach | Binary Search | Staircase Search |
| Time Complexity | O(log(M x N)) | O(M + N) |
| Auxiliary Space | O(1) | O(1) |

---

## Why Can't We Apply Flattened Binary Search?

Consider:

```text
1  4  7
2  5  8
3  6  9
```

Every row is sorted.

Every column is sorted.

However, after flattening row by row:

```text
[1, 4, 7, 2, 5, 8, 3, 6, 9]
```

The resulting array is not sorted.

Standard binary search requires a
globally sorted search sequence.

Therefore, the flattened binary search
approach used in LeetCode 74 cannot
be directly applied to LeetCode 240.

---

## Edge Cases

| Matrix | Target | Expected Output |
|--------|--------|-----------------|
| [[5]] | 5 | true |
| [[5]] | 7 | false |
| [[1,2,3,4]] | 4 | true |
| [[1],[2],[3]] | 1 | true |
| [[1,2],[3,4]] | 5 | false |
| [[1,1],[1,1]] | 1 | true |
| [[-5,-3],[-2,0]] | -3 | true |
| [[1,2],[3,4]] | 0 | false |
| [[1,2],[3,4]] | 4 | true |

---

## Important Interview Questions

### Q1. What is Staircase Search?

Staircase Search is a searching technique
used in matrices where both rows and
columns are sorted.

It eliminates one row or one column
after every unsuccessful comparison.

The movement resembles a staircase,
which is why it is called Staircase Search.

### Q2. Why start from the bottom-left corner?

Because elements above the current element
are smaller or equal, while elements to
the right are larger or equal.

This provides two distinct directions
for reducing the search space.

### Q3. Why use row-- when the target is smaller?

All remaining elements in the current
row are greater than or equal to the
current element.

If the target is smaller than the current
element, it cannot exist in that row
within the remaining search area.

Therefore, we move upward.

### Q4. Why use col++ when the target is larger?

All remaining elements above the current
element are smaller than or equal to it.

If the target is larger, it cannot exist
in that column within the remaining area.

Therefore, we move right.

### Q5. Can we start from the top-right corner?

Yes.

At the top-right corner:

Smaller target -> Move left.

Larger target -> Move down.

Both approaches require O(M + N) time.

### Q6. Why not start from the top-left corner?

Both the right and downward directions
contain larger or equal elements.

If the target is larger, we cannot
immediately determine which entire
row or column can be eliminated.

### Q7. Why not start from the bottom-right corner?

Both the left and upward directions
contain smaller or equal elements.

If the target is smaller, we cannot
immediately determine which direction
can safely eliminate a row or column.

### Q8. Why use && in the while condition?

Both indices must remain valid.

If either index crosses its boundary,
the remaining search space becomes empty.

Using OR could result in invalid
matrix access.

### Q9. Why don't we check row < matrix.length?

The row starts at matrix.length - 1.

It only decreases throughout the algorithm.

Therefore, it cannot exceed the
last valid row index.

### Q10. Why don't we check col >= 0?

The column starts at zero.

It only increases throughout the algorithm.

Therefore, it cannot become negative.

### Q11. Why use matrix[0].length?

matrix.length gives the number of rows.

matrix[0].length gives the number of columns
in the given rectangular matrix.

### Q12. Why use a while loop?

We do not know in advance how many
comparisons will be required.

The loop continues until the target
is found or the boundaries are crossed.

### Q13. Why is time complexity O(M + N)?

Every unsuccessful comparison eliminates
one row or one column.

The maximum number of examined positions
is M + N - 1.

Therefore, the time complexity is O(M + N).

### Q14. Why is auxiliary space O(1)?

The algorithm uses a fixed number of
variables regardless of matrix size.

No additional data structures are required.

### Q15. Can we use binary search?

Yes.

Since each row is sorted, we can apply
binary search independently to each row.

However, this approach does not fully
utilize the sorted columns.

### Q16. Can we apply binary search to the
entire flattened matrix?

Not necessarily.

The matrix is not guaranteed to be
globally sorted when flattened.

This is the main difference between
LeetCode 74 and LeetCode 240.

### Q17. Does the algorithm work with duplicates?

Yes.

The algorithm depends on sorted ordering,
not on the uniqueness of matrix elements.

### Q18. Does the algorithm work with negative values?

Yes.

The comparison logic works for both
positive and negative integers.

### Q19. Does the solution modify the matrix?

No.

The algorithm only reads matrix elements.

The original matrix remains unchanged.

### Q20. Is Staircase Search always faster
than row-wise binary search?

No.

For a matrix containing only one row,
binary search requires O(log N) time,
while Staircase Search may require O(N).

The matrix dimensions influence
which algorithm is more efficient.

### Q21. Can this algorithm handle an empty matrix?

The LeetCode constraints guarantee
a non-empty rectangular matrix.

For a general-purpose implementation,
we should validate the input first.

```java
if(matrix == null || matrix.length == 0
        || matrix[0].length == 0){
    return false;
}
```

This assumes that rows are non-null
and the matrix is rectangular.

### Q22. Why is the return type boolean?

The problem only asks whether
the target exists.

It does not require returning
the position or frequency of the target.

### Q23. Can we return the target's position instead?

Yes.

If the method requirement changes,
we can return the row and column indices
when the target is found.

For example:

```java
return new int[]{row, col};
```

The method return type must also
be changed accordingly.

### Q24. What is search space reduction?

Search space reduction means eliminating
positions that cannot contain the answer.

In this problem, the sorted properties
allow us to eliminate entire rows
or columns instead of individual elements.

### Q25. What is the main optimization?

The main optimization is using both
row-wise and column-wise sorting to
avoid unnecessary comparisons.

Instead of examining M x N positions,
we examine at most M + N - 1 positions.

---

## Real-Life Applications

The underlying search-space reduction
technique can be useful in:

- Searching sorted grid-based data
- Numerical computing
- Matrix-based data analysis
- Sorted lookup tables
- Monotonic data processing
- Optimization problems
- Searching ordered datasets

These applications require ordering
properties similar to those used
in this problem.

---

## Concepts Learned

- Two-dimensional arrays
- Matrix indexing
- Sorted rows and columns
- Staircase Search
- Binary Search
- Search space reduction
- Row elimination
- Column elimination
- Boundary management
- While loop
- Conditional statements
- Boolean return type
- Early termination
- Edge case handling
- Algorithm optimization
- Time and space complexity

---

## Common Mistakes to Avoid

1. Starting from the top-left corner
   without a valid elimination strategy.

2. Starting from the bottom-right corner
   without a valid elimination strategy.

3. Using matrix.length for the number
   of columns in a rectangular matrix.

4. Using row++ instead of row-- when
   starting from the bottom-left corner.

5. Using col-- instead of col++ when
   starting from the bottom-left corner.

6. Using OR instead of AND in the
   while loop condition.

7. Applying flattened binary search
   without checking global ordering.

8. Assuming that every matrix is square.

9. Returning false before eliminating
   all possible target positions.

10. Incorrectly reporting O(M x N)
    complexity for Staircase Search.

11. Ignoring negative values and duplicates.

12. Forgetting to validate empty matrices
    when working outside the given constraints.

---

## Quick Revision

Starting Position:

row = matrix.length - 1
col = 0

While Condition:

row >= 0 && col < matrix[0].length

Target Found:

matrix[row][col] == target

Return true.

Target Smaller:

row--;

Target Larger:

col++;

Target Not Found:

Return false.

Maximum Examined Positions:

M + N - 1

Time Complexity:

O(M + N)

Auxiliary Space Complexity:

O(1)

---

## Key Takeaway

Efficient searching depends on understanding
the properties of the input.

A matrix with sorted rows and columns
allows us to eliminate entire rows
or columns after unsuccessful comparisons.

Instead of blindly examining every element,
Staircase Search systematically reduces
the search space.

Choosing the correct starting position
and movement direction is the key
to solving this problem efficiently.

---

## Related Problems for Practice

- LeetCode 74 – Search a 2D Matrix
- LeetCode 704 – Binary Search
- LeetCode 54 – Spiral Matrix
- LeetCode 1572 – Matrix Diagonal Sum
- LeetCode 378 – Kth Smallest Element in a Sorted Matrix
- LeetCode 1351 – Count Negative Numbers in a Sorted Matrix
- LeetCode 1428 – Leftmost Column with at Least a One
- LeetCode 1337 – The K Weakest Rows in a Matrix

---

## Progress

Day: 86/100

Language: Java

Difficulty: Medium

Approach: Staircase Search Algorithm

Remaining Days: 14

GitHub:

https://github.com/Bharat-Singh97/JAVA-WorkSpace
