# Day 84 – Spiral Matrix

## Problem Information

- LeetCode Problem: 54
- Difficulty: Medium
- Language: Java
- Topics: Array, Matrix, Simulation, Boundary Traversal
- Approach: Boundary-Based Spiral Traversal

## Problem Link

https://leetcode.com/problems/spiral-matrix/

---

## Problem Statement

Given an m x n matrix, return all elements
of the matrix in spiral order.

The traversal must follow a clockwise
direction, starting from the top-left element.

The four traversal directions are:

1. Left to Right
2. Top to Bottom
3. Right to Left
4. Bottom to Top

After completing the outer layer,
continue traversing the inner layers
until all elements have been visited.

---

## Examples

### Example 1

Input:

matrix = [
    [1, 2, 3],
    [4, 5, 6],
    [7, 8, 9]
]

Output:

[1, 2, 3, 6, 9, 8, 7, 4, 5]

### Example 2

Input:

matrix = [
    [1,  2,  3,  4],
    [5,  6,  7,  8],
    [9, 10, 11, 12]
]

Output:

[1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]

---

## Constraints

- m == matrix.length
- n == matrix[i].length
- 1 <= m, n <= 10
- -100 <= matrix[i][j] <= 100

---

## Approach: Boundary-Based Spiral Traversal

### Intuition

Instead of using an additional visited
matrix, we can maintain four boundaries
to represent the unvisited portion
of the matrix.

These boundaries are:

- startRow: First unvisited row
- endRow: Last unvisited row
- startCol: First unvisited column
- endCol: Last unvisited column

We traverse the outer layer in four
directions and then shrink the boundaries.

This process continues until no
unvisited elements remain.

---

## Boundary Representation

```text
             startCol       endCol
                 ↓             ↓

startRow →       1   2   3   4
                 5   6   7   8
                 9  10  11  12
endRow   →      13  14  15  16
```

Traversal order:

```text
1  →  2  →  3  →  4
                  ↓
5     6     7     8
↑                 ↓
9    10    11    12
↑                 ↓
13 ← 14 ← 15 ← 16
```

After completing the outer layer,
the remaining matrix is:

```text
6   7
10  11
```

---

## My Initial Mistake

Initially, I used:

```java
System.out.print(matrix[startRow][j] + " ");
```

This prints the matrix elements but
does not store them in a collection.

The problem requires returning:

```java
List<Integer>
```

Therefore, printing the elements is
not sufficient.

I also returned a list without
declaring or initializing it.

### Correction

Declare an ArrayList:

```java
List<Integer> list = new ArrayList<>();
```

Replace printing with:

```java
list.add(matrix[startRow][j]);
```

Finally:

```java
return list;
```

---

## My Final Corrected Solution

```java
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();

        int startRow = 0;
        int endRow = matrix.length-1;
        int startCol = 0;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <=endCol ) {

            //top
            for(int j = startCol; j <=endCol; j++ ){
                list.add(matrix[startRow][j]);
            }

            // right
            for(int i = startRow + 1; i <= endRow; i++){

                list.add(matrix[i][endCol]);
            }

            //Bottom
            for(int j = endCol-1; j >= startCol; j--){
                if(startRow == endRow){
                    break;
                }
                list.add(matrix[endRow][j]);
            }

            //left
            for(int i = endRow-1; i >= startRow+1; i--){
                if(startCol == endCol){
                    break;
                }
                list.add(matrix[i][startCol]);
            }

            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }

        return list;
    }
}
```

---

## Algorithm

1. Create an ArrayList to store the result.

2. Initialize the four boundaries:

   startRow = 0
   endRow = matrix.length - 1
   startCol = 0
   endCol = matrix[0].length - 1

3. Continue while both row and column
   boundaries remain valid.

4. Traverse the top boundary from
   left to right.

5. Traverse the right boundary from
   top to bottom.

6. Traverse the bottom boundary from
   right to left, if multiple rows remain.

7. Traverse the left boundary from
   bottom to top, if multiple columns remain.

8. Shrink all four boundaries.

9. Repeat until all elements are visited.

10. Return the result list.

---

## Detailed Code Explanation

### Step 1: Create the Result List

```java
List<Integer> list = new ArrayList<>();
```

The List interface defines the behavior
of an ordered collection.

ArrayList provides a resizable array
implementation of the List interface.

We use Integer instead of int because
Java generics require reference types.

Autoboxing automatically converts
int values into Integer objects.

---

### Step 2: Initialize Boundaries

```java
int startRow = 0;
int endRow = matrix.length - 1;
int startCol = 0;
int endCol = matrix[0].length - 1;
```

matrix.length represents the number of rows.

matrix[0].length represents the number
of columns in the given rectangular matrix.

We subtract 1 because Java arrays
use zero-based indexing.

For a 3 x 4 matrix:

startRow = 0
endRow = 2
startCol = 0
endCol = 3

---

### Step 3: Validate Boundaries

```java
while(startRow <= endRow && startCol <= endCol)
```

Both conditions must be true.

The remaining portion must contain
at least one valid row and one valid column.

If either boundary crosses, no valid
unvisited rectangle remains.

---

### Step 4: Top Traversal

```java
for(int j = startCol; j <= endCol; j++){
    list.add(matrix[startRow][j]);
}
```

Direction: Left to Right

The row remains fixed at startRow.

The column index increases.

Example:

```text
1 → 2 → 3
```

---

### Step 5: Right Traversal

```java
for(int i = startRow + 1; i <= endRow; i++){
    list.add(matrix[i][endCol]);
}
```

Direction: Top to Bottom

The column remains fixed at endCol.

The row index increases.

We start from startRow + 1 because
the top-right element has already
been visited during top traversal.

---

### Step 6: Bottom Traversal

```java
for(int j = endCol - 1; j >= startCol; j--){

    if(startRow == endRow){
        break;
    }

    list.add(matrix[endRow][j]);
}
```

Direction: Right to Left

The row remains fixed at endRow.

The column index decreases.

We start from endCol - 1 because
the bottom-right element has already
been visited during right traversal.

The condition:

```java
if(startRow == endRow)
```

prevents duplicate elements when
only one row remains.

---

### Step 7: Left Traversal

```java
for(int i = endRow - 1; i >= startRow + 1; i--){

    if(startCol == endCol){
        break;
    }

    list.add(matrix[i][startCol]);
}
```

Direction: Bottom to Top

The column remains fixed at startCol.

The row index decreases.

We start from endRow - 1 because
the bottom-left element has already
been visited.

We stop at startRow + 1 because
the top-left element has already
been visited.

The condition:

```java
if(startCol == endCol)
```

prevents duplicate elements when
only one column remains.

---

### Step 8: Shrink the Boundaries

```java
startCol++;
startRow++;
endCol--;
endRow--;
```

After completing one layer,
all four boundaries move inward.

This allows the next iteration
to traverse the inner layer.

---

### Step 9: Return the Result

```java
return list;
```

The ArrayList contains all matrix
elements in clockwise spiral order.

---

## Detailed Dry Run

Input:

```text
1  2  3
4  5  6
7  8  9
```

Initially:

startRow = 0
endRow = 2
startCol = 0
endCol = 2

list = []

### Outer Iteration 1

#### Top Traversal

Elements:

1, 2, 3

list = [1, 2, 3]

#### Right Traversal

Elements:

6, 9

list = [1, 2, 3, 6, 9]

#### Bottom Traversal

Elements:

8, 7

list = [1, 2, 3, 6, 9, 8, 7]

#### Left Traversal

Element:

4

list = [1, 2, 3, 6, 9, 8, 7, 4]

### Update Boundaries

startRow = 1
endRow = 1
startCol = 1
endCol = 1

Remaining matrix:

[5]

### Outer Iteration 2

Top traversal adds 5.

list = [1, 2, 3, 6, 9, 8, 7, 4, 5]

Right, bottom and left loops have
no valid iterations.

### Update Boundaries

startRow = 2
endRow = 0
startCol = 2
endCol = 0

The while condition becomes false.

Final Output:

[1, 2, 3, 6, 9, 8, 7, 4, 5]

---

## Dry Run Table

| Layer | Direction | Elements Added | Result |
|-------|-----------|----------------|--------|
| 1 | Top | 1, 2, 3 | [1,2,3] |
| 1 | Right | 6, 9 | [1,2,3,6,9] |
| 1 | Bottom | 8, 7 | [1,2,3,6,9,8,7] |
| 1 | Left | 4 | [1,2,3,6,9,8,7,4] |
| 2 | Top | 5 | [1,2,3,6,9,8,7,4,5] |

---

## Further Refinement

The original corrected solution is
already asymptotically optimal.

However, the bottom and left boundary
conditions can be moved outside their
respective loops.

This avoids repeated condition checking
and makes the code more readable.

```java
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();

        int startRow = 0;
        int endRow = matrix.length - 1;
        int startCol = 0;
        int endCol = matrix[0].length - 1;

        while(startRow <= endRow && startCol <= endCol){

            // Top
            for(int j = startCol; j <= endCol; j++){
                list.add(matrix[startRow][j]);
            }

            // Right
            for(int i = startRow + 1; i <= endRow; i++){
                list.add(matrix[i][endCol]);
            }

            // Bottom
            if(startRow != endRow){
                for(int j = endCol - 1; j >= startCol; j--){
                    list.add(matrix[endRow][j]);
                }
            }

            // Left
            if(startCol != endCol){
                for(int i = endRow - 1; i >= startRow + 1; i--){
                    list.add(matrix[i][startCol]);
                }
            }

            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }

        return list;
    }
}
```

---

## Complexity Analysis

Let:

M = Number of rows
N = Number of columns

### Time Complexity: O(M x N)

Every matrix element is visited
exactly once.

Although the algorithm contains
four for loops inside a while loop,
each loop processes a different
portion of the matrix.

The total number of elements visited
is M x N.

ArrayList insertion takes amortized
O(1) time per element.

Therefore:

Time Complexity = O(M x N)

### Auxiliary Space Complexity: O(1)

The algorithm uses a fixed number
of boundary and loop variables.

No additional visited matrix,
recursion stack or temporary matrix
is required.

Excluding the output list:

Auxiliary Space Complexity = O(1)

### Output Space Complexity: O(M x N)

The result list stores every
element of the matrix.

Therefore:

Output Space Complexity = O(M x N)

Including the output list, total
additional space is O(M x N).

---

## Approach Comparison

| Approach | Time | Auxiliary Space | Output Space |
|----------|------|-----------------|--------------|
| My Corrected Solution | O(M x N) | O(1) | O(M x N) |
| Refined Boundary Solution | O(M x N) | O(1) | O(M x N) |

Both approaches are asymptotically optimal.

The refined solution improves readability
and avoids repeated boundary checks.

---

## Edge Cases

### Case 1: Single Element

Input:

[[1]]

Output:

[1]

### Case 2: Single Row

Input:

[[1,2,3,4]]

Output:

[1,2,3,4]

The bottom traversal must not
visit the same row again.

### Case 3: Single Column

Input:

[[1],[2],[3],[4]]

Output:

[1,2,3,4]

The left traversal must not
visit the same column again.

### Case 4: Rectangular Matrix

Input:

[[1,2,3],[4,5,6]]

Output:

[1,2,3,6,5,4]

### Case 5: Square Matrix

Input:

[[1,2],[3,4]]

Output:

[1,2,4,3]

### Case 6: Duplicate Values

Input:

[[1,1],[1,1]]

Output:

[1,1,1,1]

The algorithm traverses positions,
not unique values.

### Case 7: Negative Values

Input:

[[-1,-2],[-3,-4]]

Output:

[-1,-2,-4,-3]

The traversal does not depend on
the values stored in the matrix.

---

## Important Interview Questions

### Q1. What is spiral traversal?

Spiral traversal is a technique
for visiting matrix elements layer
by layer in a spiral pattern.

In this problem, the traversal
follows a clockwise direction.

### Q2. Why do we need four boundaries?

Four boundaries represent the remaining
unvisited rectangular portion of the matrix.

They help us traverse the matrix
without maintaining a separate visited array.

### Q3. Why use && instead of ||?

Both row and column boundaries
must remain valid.

If either boundary crosses,
the remaining rectangle is empty.

Using OR could allow traversal
to continue with invalid indices.

### Q4. Why use startRow + 1 during right traversal?

The top-right element has already
been visited during top traversal.

Starting from startRow would
add a duplicate element.

### Q5. Why use endCol - 1 during bottom traversal?

The bottom-right element has already
been visited during right traversal.

Therefore, we skip that position.

### Q6. Why use endRow - 1 during left traversal?

The bottom-left element has already
been visited during bottom traversal
when multiple rows and columns remain.

Starting from endRow would
visit that element again.

### Q7. Why check startRow == endRow?

This condition indicates that
only one row remains.

The top traversal has already
visited every element of that row.

Bottom traversal would produce duplicates.

### Q8. Why check startCol == endCol?

This condition indicates that
only one column remains.

Top and right traversals have
already visited that column.

Left traversal would produce duplicates.

### Q9. Why use break?

The break statement immediately
terminates the current loop.

It prevents unnecessary traversal
when the boundary condition is invalid.

### Q10. Can we replace break with continue?

Using continue could still prevent
duplicate insertion in this specific code.

However, it would unnecessarily
continue checking the remaining iterations.

Using break or placing the condition
outside the loop is preferable.

### Q11. Why use ArrayList?

ArrayList provides a dynamically
resizable collection and preserves
insertion order.

This makes it suitable for storing
elements in spiral order.

### Q12. Why use List<Integer> instead of ArrayList<Integer>?

List is an interface.

ArrayList is its implementation.

Programming to an interface provides
flexibility and reduces dependency
on a specific implementation.

### Q13. Why can't we use List<int>?

Java generics require reference types.

int is a primitive type.

Integer is its corresponding
wrapper class.

### Q14. What is autoboxing?

Autoboxing is the automatic conversion
of a primitive value into its
corresponding wrapper object.

Example:

```java
list.add(10);
```

Java automatically converts the int
value into an Integer reference.

### Q15. Why use matrix[0].length?

matrix.length gives the number of rows.

matrix[0].length gives the number
of columns in the first row.

The problem guarantees a non-empty
rectangular matrix.

### Q16. Can this solution handle an empty matrix?

The given constraints exclude empty matrices.

For a general-purpose implementation,
we should validate the input before
accessing matrix[0].

Example:

```java
if(matrix == null || matrix.length == 0
        || matrix[0].length == 0){
    return new ArrayList<>();
}
```

This check assumes that non-empty
rows are non-null and rectangular.

### Q17. Why is time complexity O(M x N)?

Every matrix element is visited
exactly once.

The total work is proportional
to the total number of elements.

### Q18. Can we achieve better time complexity?

No.

Every matrix element must be
included in the result.

Therefore, any correct algorithm
requires at least Omega(M x N) time.

### Q19. Why is auxiliary space O(1)?

Only a fixed number of variables
are used apart from the output list.

The output list is excluded from
auxiliary space analysis.

### Q20. Does this solution modify the original matrix?

No.

The algorithm only reads matrix
elements and stores their values
in the result list.

### Q21. Can we solve this using a visited matrix?

Yes.

We can maintain a boolean matrix
to track visited positions and
change direction when necessary.

However, that approach requires
O(M x N) auxiliary space.

The boundary-based approach avoids
this additional memory.

### Q22. Can we solve this recursively?

Yes.

We can traverse one layer and
recursively process the inner layer.

However, recursion introduces
additional stack memory.

The iterative approach avoids it.

### Q23. Does this algorithm work for rectangular matrices?

Yes.

Row and column boundaries are
maintained independently.

The matrix does not need to be square.

### Q24. What is the difference between print and return?

Printing displays a value on
the console.

Returning sends a value back
to the method caller.

LeetCode evaluates the returned
result for this problem.

### Q25. Why move the boundary checks outside the loops?

The boundary values remain unchanged
during each individual traversal loop.

Therefore, repeatedly checking the
same condition is unnecessary.

Moving the check outside improves
readability and avoids repeated comparisons.

---

## Real-Life Applications

Spiral traversal and boundary-based
matrix processing can be useful in:

- Image processing
- Grid-based games
- Robot navigation patterns
- Matrix visualization
- Layer-based data processing
- Grid animation
- Generating spiral matrices

---

## Concepts Learned

- Two-dimensional arrays
- Row and column indexing
- Matrix traversal
- Spiral traversal
- Boundary-based algorithms
- Nested loops
- ArrayList
- List interface
- Generics
- Wrapper classes
- Autoboxing
- Break statement
- Conditional statements
- Edge case handling
- Amortized complexity
- Auxiliary space vs output space
- Asymptotic optimality

---

## Common Mistakes to Avoid

1. Printing elements instead of returning a list.

2. Forgetting to initialize the ArrayList.

3. Confusing matrix.length with matrix[0].length.

4. Using incorrect starting indices.

5. Visiting corner elements more than once.

6. Forgetting single-row edge cases.

7. Forgetting single-column edge cases.

8. Using OR instead of AND in the while condition.

9. Forgetting to shrink the boundaries.

10. Assuming that every matrix is square.

11. Assuming nested loops always mean O(N²).

12. Ignoring the difference between auxiliary
    space and output space.

---

## Quick Revision

Four boundaries:

startRow = 0
endRow = matrix.length - 1
startCol = 0
endCol = matrix[0].length - 1

Traversal:

Top    -> Left to Right
Right  -> Top to Bottom
Bottom -> Right to Left
Left   -> Bottom to Top

Boundary updates:

startRow++
startCol++
endRow--
endCol--

Return:

list

Time Complexity: O(M x N)

Auxiliary Space Complexity: O(1)

Output Space Complexity: O(M x N)

---

## Key Takeaway

Boundary management is a powerful
technique for solving matrix-based problems.

By maintaining four boundaries,
we can traverse every matrix element
exactly once without using additional
visited storage.

Correct return types, proper loop
conditions and careful edge case
handling are equally important
for writing reliable algorithms.

---

## Related Problems for Future Practice

- LeetCode 59 – Spiral Matrix II
- LeetCode 885 – Spiral Matrix III
- LeetCode 2326 – Spiral Matrix IV
- LeetCode 48 – Rotate Image
- LeetCode 73 – Set Matrix Zeroes
- LeetCode 1572 – Matrix Diagonal Sum
- LeetCode 867 – Transpose Matrix
- LeetCode 498 – Diagonal Traverse

---

## Progress

Day: 84/100

Language: Java

Difficulty: Medium

Approach: Boundary-Based Spiral Traversal

Remaining Days: 16

GitHub:

https://github.com/Bharat-Singh97/JAVA-WorkSpace
