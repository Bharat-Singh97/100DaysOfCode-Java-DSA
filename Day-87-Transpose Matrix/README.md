# Day 87 – Transpose Matrix

## Problem Information

- LeetCode Problem: 867
- Difficulty: Easy
- Language: Java
- Topics: Array, Matrix, Simulation, Index Manipulation
- Approach: Matrix Transposition Using Index Swapping

## Problem Link

https://leetcode.com/problems/transpose-matrix/

---

## Problem Statement

Given a two-dimensional integer array matrix,
return its transpose.

The transpose of a matrix is obtained by
converting its rows into columns and its
columns into rows.

If the original matrix has dimensions m x n,
the transposed matrix has dimensions n x m.

---

## Examples

### Example 1: Square Matrix

Input:

matrix = [
    [1, 2, 3],
    [4, 5, 6],
    [7, 8, 9]
]

Output:

[
    [1, 4, 7],
    [2, 5, 8],
    [3, 6, 9]
]

### Example 2: Rectangular Matrix

Input:

matrix = [
    [1, 2, 3],
    [4, 5, 6]
]

Output:

[
    [1, 4],
    [2, 5],
    [3, 6]
]

Original Dimensions: 2 x 3

Transpose Dimensions: 3 x 2

---

## Constraints

- m == matrix.length
- n == matrix[i].length
- 1 <= m, n <= 1000
- 1 <= m * n <= 100000
- -10^9 <= matrix[i][j] <= 10^9

---

## Understanding Matrix Transposition

Consider the following matrix:

```text
       C0  C1  C2

R0      1   2   3
R1      4   5   6
```

Number of rows = 2

Number of columns = 3

Original dimensions = 2 x 3

After transposition:

```text
       C0  C1

R0      1   4
R1      2   5
R2      3   6
```

Number of rows = 3

Number of columns = 2

Transpose dimensions = 3 x 2

The first row of the original matrix
becomes the first column of the transpose.

The second row of the original matrix
becomes the second column of the transpose.

---

## Mathematical Relationship

Original position:

matrix[i][j]

Transposed position:

transpose[j][i]

Therefore:

(i, j) -> (j, i)

Examples:

(0,0) -> (0,0)
(0,1) -> (1,0)
(0,2) -> (2,0)
(1,0) -> (0,1)
(1,1) -> (1,1)
(1,2) -> (2,1)

The element values remain unchanged.

Only their positions are transformed.

---

## Approach 1: Using an Additional Matrix — My Solution

### Intuition

The transpose of an m x n matrix
has dimensions n x m.

Therefore, we first create a new matrix
with reversed dimensions.

Next, we traverse every element of the
original matrix using nested loops.

For each element, interchange its
row and column indices while copying
it into the new matrix.

---

## My Java Solution

```java
class Solution {
    public int[][] transpose(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int transpose[][] = new int[n][m];

        for(int i = 0; i < m; i++){

            for(int j = 0; j < n; j++){

                transpose[j][i] = matrix[i][j];

            }
        }

        return transpose;
    }
}
```

---

## Algorithm

1. Find the number of rows:

   m = matrix.length

2. Find the number of columns:

   n = matrix[0].length

3. Create a new matrix with dimensions n x m.

4. Traverse the original matrix using
   two nested loops.

5. Copy each element into its transposed
   position:

   transpose[j][i] = matrix[i][j]

6. Repeat until every element has been copied.

7. Return the transposed matrix.

---

## Detailed Code Explanation

### Step 1: Find the Number of Rows

```java
int m = matrix.length;
```

In Java, a two-dimensional array is
an array of arrays.

matrix.length returns the number
of rows in the matrix.

For the given example:

m = 2

---

### Step 2: Find the Number of Columns

```java
int n = matrix[0].length;
```

matrix[0] represents the first row.

matrix[0].length returns the number
of elements in the first row.

Since the problem guarantees a
rectangular matrix, every row
contains the same number of columns.

For the given example:

n = 3

---

### Step 3: Create the Transpose Matrix

```java
int transpose[][] = new int[n][m];
```

The original matrix has dimensions m x n.

The transpose must have dimensions n x m.

Therefore:

new int[3][2]

Initially, Java initializes every
integer array element to zero.

```text
0  0
0  0
0  0
```

---

### Step 4: Traverse the Original Matrix

```java
for(int i = 0; i < m; i++){
    for(int j = 0; j < n; j++){
```

The outer loop traverses the rows.

The inner loop traverses the columns.

Together, they visit every element
of the original matrix exactly once.

---

### Step 5: Interchange the Indices

```java
transpose[j][i] = matrix[i][j];
```

This is the most important statement
in the entire algorithm.

The original row index becomes the
column index of the transpose.

The original column index becomes
the row index of the transpose.

For example:

matrix[0][2] = 3

Therefore:

transpose[2][0] = 3

---

### Step 6: Return the Result

```java
return transpose;
```

After both loops complete, the new
matrix contains all elements in
their transposed positions.

The original matrix remains unchanged.

---

## Detailed Dry Run

Input:

```text
1  2  3
4  5  6
```

Initially:

m = 2

n = 3

transpose = new int[3][2]

```text
0  0
0  0
0  0
```

### Iteration 1

i = 0
j = 0

transpose[0][0] = matrix[0][0]

transpose[0][0] = 1

```text
1  0
0  0
0  0
```

### Iteration 2

i = 0
j = 1

transpose[1][0] = matrix[0][1]

transpose[1][0] = 2

```text
1  0
2  0
0  0
```

### Iteration 3

i = 0
j = 2

transpose[2][0] = matrix[0][2]

transpose[2][0] = 3

```text
1  0
2  0
3  0
```

### Iteration 4

i = 1
j = 0

transpose[0][1] = matrix[1][0]

transpose[0][1] = 4

```text
1  4
2  0
3  0
```

### Iteration 5

i = 1
j = 1

transpose[1][1] = matrix[1][1]

transpose[1][1] = 5

```text
1  4
2  5
3  0
```

### Iteration 6

i = 1
j = 2

transpose[2][1] = matrix[1][2]

transpose[2][1] = 6

```text
1  4
2  5
3  6
```

Both loops terminate.

Return transpose.

---

## Dry Run Table

| i | j | Original Position | Transposed Position | Value |
|---|---|-------------------|---------------------|-------|
| 0 | 0 | matrix[0][0] | transpose[0][0] | 1 |
| 0 | 1 | matrix[0][1] | transpose[1][0] | 2 |
| 0 | 2 | matrix[0][2] | transpose[2][0] | 3 |
| 1 | 0 | matrix[1][0] | transpose[0][1] | 4 |
| 1 | 1 | matrix[1][1] | transpose[1][1] | 5 |
| 1 | 2 | matrix[1][2] | transpose[2][1] | 6 |

Final Output:

```text
[
    [1, 4],
    [2, 5],
    [3, 6]
]
```

---

## Why Is This Algorithm Correct?

For every element at position (i, j)
in the original matrix, the definition
of transposition requires that element
to appear at position (j, i).

The nested loops visit every valid
original matrix position exactly once.

The assignment:

transpose[j][i] = matrix[i][j]

places each element into its correct
transposed position.

Every output position is filled exactly once.

Therefore, after both loops terminate,
the resulting matrix is the transpose
of the original matrix.

---

## Complexity Analysis

Let:

m = Number of rows
n = Number of columns

### Time Complexity: O(m x n)

The outer loop executes m times.

For every outer loop iteration,
the inner loop executes n times.

Total iterations:

m x n

Each iteration performs a constant-time
array assignment.

Therefore:

Time Complexity = O(m x n)

### Output Space Complexity: O(m x n)

A new matrix of dimensions n x m
is created to store the result.

The total number of elements is:

n x m

Therefore:

Output Space Complexity = O(m x n)

### Auxiliary Space Complexity: O(1)

Excluding the required output matrix,
the algorithm uses only a fixed number
of variables:

m, n, i and j.

Therefore:

Auxiliary Space Complexity = O(1)

If the output matrix is included
in the extra space calculation,
the space complexity is O(m x n).

---

## Approach 2: In-place Transpose for Square Matrices

### Intuition

If the original matrix is square,
its dimensions remain unchanged
after transposition.

Therefore, we can swap corresponding
elements across the primary diagonal
without creating another matrix.

Original matrix:

```text
1  2  3
4  5  6
7  8  9
```

Required swaps:

matrix[0][1] <-> matrix[1][0]

matrix[0][2] <-> matrix[2][0]

matrix[1][2] <-> matrix[2][1]

Primary diagonal elements remain
at their original positions.

---

## Java Solution — Square Matrix Only

```java
class Solution {
    public int[][] transpose(int[][] matrix) {

        int n = matrix.length;

        for(int i = 0; i < n; i++){

            for(int j = i + 1; j < n; j++){

                int temp = matrix[i][j];

                matrix[i][j] = matrix[j][i];

                matrix[j][i] = temp;

            }
        }

        return matrix;
    }
}
```

Important:

This approach is only valid for
square matrices.

It is not a complete general-purpose
solution for LeetCode 867 because
rectangular matrices are also allowed.

---

## Why Do We Use j = i + 1?

Consider the following matrix:

```text
1  2  3
4  5  6
7  8  9
```

We divide the matrix into three parts:

```text
D  U  U
L  D  U
L  L  D
```

D = Primary diagonal
U = Upper triangle
L = Lower triangle

The upper triangle follows:

j > i

Therefore, starting the inner loop
from i + 1 ensures that only upper
triangle elements are visited.

Each upper triangle element is
swapped with its corresponding
lower triangle element.

The primary diagonal is skipped
because those elements do not
change their positions.

---

## What Happens If j Starts from 0?

Suppose we swap:

matrix[0][1] with matrix[1][0]

Later, the loops also visit:

matrix[1][0] and matrix[0][1]

The same pair is swapped again.

This restores the original values.

If every pair is swapped twice,
the original matrix is obtained
instead of its transpose.

Therefore, we must traverse only
one triangular half of the matrix.

---

## In-place Transpose Dry Run

Input:

```text
1  2  3
4  5  6
7  8  9
```

### Swap 1

i = 0
j = 1

Swap 2 and 4.

```text
1  4  3
2  5  6
7  8  9
```

### Swap 2

i = 0
j = 2

Swap 3 and 7.

```text
1  4  7
2  5  6
3  8  9
```

### Swap 3

i = 1
j = 2

Swap 6 and 8.

```text
1  4  7
2  5  8
3  6  9
```

Final Output:

```text
1  4  7
2  5  8
3  6  9
```

---

## In-place Approach Complexity

For an n x n square matrix:

Number of swaps:

n(n - 1) / 2

For n = 3:

3(3 - 1) / 2 = 3 swaps

Time Complexity: O(n²)

Auxiliary Space Complexity: O(1)

No additional matrix is created.

---

## Approach Comparison

| Feature | Additional Matrix | In-place Transpose |
|---------|-------------------|--------------------|
| Time Complexity | O(m x n) | O(n²) |
| Auxiliary Space | O(1), excluding output | O(1) |
| Additional Matrix Space | O(m x n) | O(1) |
| Square Matrix Supported | Yes | Yes |
| Rectangular Matrix Supported | Yes | No |
| Modifies Original Matrix | No | Yes |
| Suitable for All LC 867 Inputs | Yes | No |

My original solution is the correct
general-purpose approach for this problem.

The in-place approach is useful for
understanding square matrix transformations.

---

## Mathematical Properties of Transpose

### Property 1: Dimensions Are Reversed

If A has dimensions m x n,

then transpose(A) has dimensions n x m.

### Property 2: Double Transpose

Transposing a matrix twice gives
back the original matrix.

(Aᵀ)ᵀ = A

### Property 3: Primary Diagonal

Primary diagonal elements remain
at their original positions.

Because:

(i, i) -> (i, i)

### Property 4: Symmetric Matrix

A square matrix is symmetric if
it is equal to its transpose.

A = Aᵀ

Example:

```text
1  2  3
2  4  5
3  5  6
```

Its transpose is identical to
the original matrix.

### Property 5: Transpose of Matrix Addition

(A + B)ᵀ = Aᵀ + Bᵀ

For matrices with compatible dimensions.

### Property 6: Transpose of Matrix Multiplication

(AB)ᵀ = BᵀAᵀ

The multiplication order is reversed
when taking the transpose.

---

## Edge Cases

| Input | Expected Output |
|-------|-----------------|
| [[5]] | [[5]] |
| [[1,2,3]] | [[1],[2],[3]] |
| [[1],[2],[3]] | [[1,2,3]] |
| [[1,2],[3,4]] | [[1,3],[2,4]] |
| [[1,2,3],[4,5,6]] | [[1,4],[2,5],[3,6]] |
| [[-1,-2],[-3,-4]] | [[-1,-3],[-2,-4]] |
| [[0,0],[0,0]] | [[0,0],[0,0]] |
| [[1,2],[2,1]] | [[1,2],[2,1]] |

---

## Important Interview Questions

### Q1. What is the transpose of a matrix?

The transpose is a matrix transformation
in which rows become columns and
columns become rows.

### Q2. What is the mathematical formula?

If B is the transpose of A:

B[j][i] = A[i][j]

### Q3. Why do we create new int[n][m]?

Because the number of rows and columns
is reversed after transposition.

An m x n matrix becomes an n x m matrix.

### Q4. Why do we use transpose[j][i]
instead of transpose[i][j]?

Because transposition requires
interchanging the row and column indices.

Using transpose[i][j] would preserve
the original positions instead.

For rectangular matrices, it could
also cause an index-out-of-bounds error.

### Q5. What does matrix.length return?

It returns the number of rows
in the two-dimensional array.

### Q6. What does matrix[0].length return?

It returns the number of elements
in the first row.

For a rectangular matrix, this is
the number of columns.

### Q7. Why do we use nested loops?

Every element of the original matrix
must be copied into its corresponding
transposed position.

The outer loop handles rows.

The inner loop handles columns.

### Q8. Can we transpose a square matrix in-place?

Yes.

We can swap corresponding elements
across the primary diagonal.

### Q9. Why can't we use the same in-place
approach for rectangular matrices?

Because their dimensions change
after transposition.

Java array lengths are fixed
after creation.

A 2 x 3 array cannot directly
be resized into a 3 x 2 array.

### Q10. Why use j = i + 1 in in-place transpose?

It ensures that only upper triangle
elements are visited.

Each corresponding pair is swapped
exactly once.

### Q11. Can we use the lower triangle instead?

Yes.

For example:

```java
for(int i = 0; i < n; i++){
    for(int j = 0; j < i; j++){

        int temp = matrix[i][j];
        matrix[i][j] = matrix[j][i];
        matrix[j][i] = temp;

    }
}
```

This also swaps every required pair once.

### Q12. What happens if we swap all positions?

Each off-diagonal pair is swapped twice.

The second swap reverses the first swap.

Therefore, the original matrix is restored.

### Q13. Why don't we swap primary diagonal elements?

Their row and column indices are equal.

Swapping them with themselves
does not change their positions.

### Q14. What happens when a matrix is
transposed twice?

The original matrix is obtained.

(Aᵀ)ᵀ = A

### Q15. What is a symmetric matrix?

A square matrix that is equal
to its transpose.

A = Aᵀ

### Q16. Can a rectangular matrix be symmetric?

Not under the standard mathematical
definition of a symmetric matrix.

A symmetric matrix must be square.

### Q17. Does the transpose change element values?

No.

It changes only the positions
of the elements.

### Q18. Why is the time complexity O(m x n)?

Every element is processed once.

There are m x n elements.

Therefore, the total time complexity
is O(m x n).

### Q19. Can we optimize the time complexity further?

Not for constructing the transpose
of an arbitrary matrix.

Every output element must be filled.

Therefore, O(m x n) is asymptotically optimal.

### Q20. What is the space complexity?

The output matrix requires O(m x n) space.

Excluding the output, the algorithm
uses O(1) auxiliary space.

### Q21. Does my solution modify the original matrix?

No.

It creates a separate matrix
and copies the values into it.

### Q22. Does the in-place approach modify
the original matrix?

Yes.

It swaps elements directly inside
the original matrix.

### Q23. Is int transpose[][] valid Java syntax?

Yes.

Both declarations are valid:

```java
int transpose[][];
int[][] transpose;
```

However, int[][] transpose is generally
preferred because the array dimensions
are written together with the data type.

### Q24. What happens if we write new int[m][n]?

For a square matrix, the dimensions
would still be correct.

For a rectangular matrix, the output
dimensions would be incorrect.

Accessing transpose[j][i] could cause
ArrayIndexOutOfBoundsException.

### Q25. How is transpose useful in Rotate Image?

A square matrix can be rotated
90 degrees clockwise by:

1. Transposing the matrix.
2. Reversing every row.

This is an important approach for
LeetCode 48 – Rotate Image.

---

## Real-Life Applications

Matrix transposition is useful in:

### 1. Image Processing

Images can be represented as matrices
of pixel values.

Transposition reflects an image
across its main diagonal and can
be combined with other operations
to perform rotations.

### 2. Machine Learning

Transposition is frequently used
in matrix multiplication, feature
representation and linear algebra.

### 3. Data Analysis

Rows representing observations
can be converted into columns
for different analytical operations.

### 4. Spreadsheet Applications

Transposition converts horizontal
data into vertical data and vice versa.

### 5. Computer Graphics

Matrix transformations are used
in geometric and graphical computations.

### 6. Scientific Computing

Transposition is a fundamental
operation in numerical mathematics
and engineering calculations.

---

## Concepts Learned

- Two-dimensional arrays
- Array of arrays in Java
- Square matrices
- Rectangular matrices
- Matrix transposition
- Row and column indexing
- Nested loops
- Array initialization
- Default integer values
- Index manipulation
- In-place algorithms
- Swapping using temporary variables
- Primary diagonal
- Upper triangular matrix region
- Lower triangular matrix region
- Symmetric matrix
- Mathematical matrix properties
- Time complexity
- Auxiliary space complexity
- Output space complexity

---

## Common Mistakes to Avoid

1. Creating new int[m][n] instead
   of new int[n][m].

2. Writing transpose[i][j]
   instead of transpose[j][i].

3. Confusing the number of rows
   with the number of columns.

4. Assuming every matrix is square.

5. Applying the square matrix
   in-place approach to rectangular matrices.

6. Swapping every pair twice
   during in-place transposition.

7. Using incorrect loop boundaries.

8. Confusing transposition with
   90-degree matrix rotation.

9. Incorrectly reporting O(1) total
   additional space while allocating
   a new output matrix.

10. Returning the original matrix
    instead of the transposed matrix
    in the additional-matrix approach.

---

## Quick Revision

Original Dimensions:

m x n

Transpose Dimensions:

n x m

Number of Rows:

matrix.length

Number of Columns:

matrix[0].length

Create Output Matrix:

int[][] transpose = new int[n][m];

Index Transformation:

(i, j) -> (j, i)

Main Logic:

transpose[j][i] = matrix[i][j];

In-place Transpose:

Swap matrix[i][j] and matrix[j][i]

Inner Loop:

j = i + 1

Applicable to:

Square matrices only

Double Transpose:

(Aᵀ)ᵀ = A

Time Complexity:

O(m x n)

Output Space Complexity:

O(m x n)

Auxiliary Space Complexity:

O(1), excluding output

---

## Key Takeaway

Matrix transposition demonstrates
how mathematical relationships
can simplify array transformations.

Instead of changing element values,
we transform their positions by
interchanging row and column indices.

Understanding this fundamental
operation provides a strong foundation
for advanced matrix problems,
including image rotation and
other in-place transformations.

---

## Related Problems for Practice

- LeetCode 54 – Spiral Matrix (Completed Day 84)
- LeetCode 1572 – Matrix Diagonal Sum (Completed Day 85)
- LeetCode 240 – Search a 2D Matrix II (Completed Day 86)
- LeetCode 48 – Rotate Image
- LeetCode 832 – Flipping an Image
- LeetCode 766 – Toeplitz Matrix
- LeetCode 1351 – Count Negative Numbers in a Sorted Matrix
- LeetCode 1380 – Lucky Numbers in a Matrix
- LeetCode 1672 – Richest Customer Wealth
- LeetCode 566 – Reshape the Matrix
- LeetCode 1886 – Determine Whether Matrix Can Be Obtained By Rotation

---

## Progress

Day: 87/100

Language: Java

Difficulty: Easy

Approach: Matrix Transposition Using Index Swapping

Remaining Days: 13

GitHub:

https://github.com/Bharat-Singh97/JAVA-WorkSpace
