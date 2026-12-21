# 🚀 Day 88 – Second Largest Element & Rotate Image

## 📌 100 Days of Code Challenge

- Day: 88/100
- Language: Java
- Problems Practiced: 2
- Topics: Array, Matrix, Transpose, Two Pointers
- Status: Completed
- Remaining Days: 12

---

# Problem 1: Second Largest Element

## Problem Details

- Platform: GeeksforGeeks
- Difficulty: Easy
- Topic: Array
- Approach: Single Pass Traversal

Problem Link:
https://www.geeksforgeeks.org/problems/second-largest3735/1

## Problem Statement

Given an array of positive integers, find the second
largest distinct element in the array.

If the second largest element does not exist,
return -1.

The second largest element must be different
from the largest element.

## Examples

### Example 1

Input:
arr = [12, 35, 1, 10, 34, 1, 35, 20]

Output:
34

Explanation:
Largest element = 35
Second largest distinct element = 34

### Example 2

Input:
arr = [10, 20, 30, 40]

Output:
30

### Example 3

Input:
arr = [10, 20, 30, 30]

Output:
20

Explanation:
Duplicate largest elements are not considered
as second largest elements.

### Example 4

Input:
arr = [5, 5, 5, 5]

Output:
-1

Explanation:
There is only one distinct element.

---

## Approach 1: Sorting Approach

### Idea

1. Sort the array.
2. The last element becomes the largest element.
3. Traverse backwards from the second-last element.
4. Return the first element different from the largest.
5. Return -1 if no distinct element exists.

### Java Code

```java
import java.util.Arrays;

class Solution {
    public int getSecondLargest(int[] arr) {

        Arrays.sort(arr);

        int largest = arr[arr.length - 1];

        for(int i = arr.length - 2; i >= 0; i--){

            if(arr[i] != largest){
                return arr[i];
            }
        }

        return -1;
    }
}
```

### Complexity

- Time Complexity: O(n log n)
- Auxiliary Space: Depends on the sorting implementation.

### Drawbacks

- Sorting is unnecessary.
- It modifies the original array.
- It is slower than a linear traversal.
- It violates a no-sorting requirement.

---

## Approach 2: Two Pass Traversal

### Idea

First traversal:
Find the largest element.

Second traversal:
Find the largest element that is different
from the previously identified largest element.

### Java Code

```java
class Solution {
    public int getSecondLargest(int[] arr) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        // First traversal
        for(int i = 0; i < arr.length; i++){

            if(arr[i] > largest){
                largest = arr[i];
            }
        }

        // Second traversal
        for(int i = 0; i < arr.length; i++){

            if(arr[i] != largest &&
               arr[i] > secondLargest){

                secondLargest = arr[i];
            }
        }

        if(secondLargest == Integer.MIN_VALUE){
            return -1;
        }

        return secondLargest;
    }
}
```

### Complexity

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)
- Number of traversals: Two

Although two traversals are required:

O(n) + O(n) = O(2n) = O(n)

---

## Approach 3: Optimized Single Pass Traversal

### My Solution

```java
class Solution {
    public int getSecondLargest(int[] arr) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){

            // A new largest element is found
            if(arr[i] > largest){

                // Preserve the previous largest
                secondLargest = largest;

                // Update largest
                largest = arr[i];
            }

            // Update second largest distinct element
            else if(arr[i] > secondLargest
                    && arr[i] != largest){

                secondLargest = arr[i];
            }
        }

        // No second largest element exists
        if(secondLargest == Integer.MIN_VALUE){
            return -1;
        }
        else{
            return secondLargest;
        }
    }
}
```

---

## Algorithm

1. Initialize largest with Integer.MIN_VALUE.
2. Initialize secondLargest with Integer.MIN_VALUE.
3. Traverse the array.
4. If the current element is greater than largest:
   - Store largest in secondLargest.
   - Update largest with the current element.
5. Otherwise, check whether:
   - Current element is greater than secondLargest.
   - Current element is different from largest.
6. If both conditions are true, update secondLargest.
7. Return -1 if secondLargest remains unchanged.
8. Otherwise, return secondLargest.

---

## Dry Run

Input:

arr = [12, 35, 1, 10, 34, 1, 35, 20]

Initial values:

largest = MIN_VALUE
secondLargest = MIN_VALUE

| Index | Element | Largest | Second Largest |
|-------|---------|---------|----------------|
| 0 | 12 | 12 | MIN_VALUE |
| 1 | 35 | 35 | 12 |
| 2 | 1 | 35 | 12 |
| 3 | 10 | 35 | 12 |
| 4 | 34 | 35 | 34 |
| 5 | 1 | 35 | 34 |
| 6 | 35 | 35 | 34 |
| 7 | 20 | 35 | 34 |

Final Answer: 34

---

## Mistake I Made Initially

Initially, I wrote:

```java
if(arr[i] > largest){
    largest = arr[i];
}
```

The problem was that I updated largest without
preserving its previous value.

Consider:

arr = [10, 20, 30, 40]

Every element is greater than the previous largest.

Therefore, the else-if condition never executes,
and secondLargest remains Integer.MIN_VALUE.

Incorrect Output: -1
Expected Output: 30

### Correction

```java
if(arr[i] > largest){
    secondLargest = largest;
    largest = arr[i];
}
```

### Why is the order important?

The previous largest element becomes the
second largest when a new largest is found.

If we reverse the statements:

```java
largest = arr[i];
secondLargest = largest;
```

Both variables will contain the new largest value.

This violates the distinct-element requirement.

---

## Why Does This Algorithm Work?

After processing each element:

- largest stores the maximum processed element.
- secondLargest stores the greatest distinct
  processed element smaller than largest,
  if such an element exists.

Whenever a new maximum appears, the previous
maximum becomes the second largest.

Otherwise, the current element can only improve
secondLargest if it is different from largest.

These properties remain true throughout the loop.

Therefore, after processing the complete array,
secondLargest contains the required answer.

---

## Complexity Analysis

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| Sorting | O(n log n) | Implementation dependent |
| Two Pass | O(n) | O(1) |
| Single Pass | O(n) | O(1) |

### Why is the single-pass approach preferred?

- No sorting required.
- Only one traversal.
- No additional data structure.
- Handles duplicate largest elements.
- Does not modify the original array.

---

## Edge Cases

| Input | Expected Output |
|-------|-----------------|
| [10,20,30,40] | 30 |
| [40,30,20,10] | 30 |
| [10,20,30,30] | 20 |
| [5,5,5,5] | -1 |
| [10,5] | 5 |
| [10] | -1 |
| [-10,-20,-30] | -20 |

The last two examples illustrate general array
behavior beyond typical GFG positive-integer
constraints.

### Important Sentinel Limitation

Integer.MIN_VALUE is used as an initial sentinel.

For the GFG positive-integer problem, this is safe.

However, for unrestricted integer arrays:

arr = [0, Integer.MIN_VALUE]

The actual second largest element is
Integer.MIN_VALUE.

Our final condition would incorrectly return -1.

For unrestricted integer inputs, this can be
handled using boolean flags or a long sentinel
such as Long.MIN_VALUE.

---

# Problem 2: Rotate Image (LeetCode 48)

## Problem Details

- Platform: LeetCode
- Problem Number: 48
- Difficulty: Medium
- Topics: 2D Array, Matrix, Transpose, Two Pointers

Problem Link:
https://leetcode.com/problems/rotate-image/

---

## Problem Statement

Given an n x n 2D matrix representing an image,
rotate the image by 90 degrees clockwise.

The rotation must be performed in-place.

Do not allocate another 2D matrix to perform
the rotation.

## Constraints

- matrix.length == n
- matrix[i].length == n
- 1 <= n <= 20
- -1000 <= matrix[i][j] <= 1000

---

## Example 1

Input:

[
    [1, 2, 3],
    [4, 5, 6],
    [7, 8, 9]
]

Output:

[
    [7, 4, 1],
    [8, 5, 2],
    [9, 6, 3]
]

## Example 2

Input:

[
    [5,  1,  9, 11],
    [2,  4,  8, 10],
    [13, 3,  6,  7],
    [15, 14, 12, 16]
]

Output:

[
    [15, 13, 2, 5],
    [14, 3,  4, 1],
    [12, 6,  8, 9],
    [16, 7, 10, 11]
]

---

## Prerequisite Knowledge

Before solving this problem, understand:

1. 2D array indexing.
2. Matrix transposition.
3. Swapping two elements.
4. Reversing an array.
5. Two Pointer Approach.
6. In-place algorithms.

Related Previous Problem:

Day 87 – Transpose Matrix (LeetCode 867)

---

## Approach 1: Additional Matrix

### Idea

For a clockwise rotation, an element located at:

matrix[i][j]

moves to:

result[j][n - 1 - i]

### Index Mapping

Original position (i, j)
New position      (j, n - 1 - i)

### Java Code

```java
class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length;

        int[][] result = new int[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){

                result[j][n - 1 - i] = matrix[i][j];
            }
        }

        // Copy values into the original matrix
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){

                matrix[i][j] = result[i][j];
            }
        }
    }
}
```

### Complexity

- Time Complexity: O(n²)
- Auxiliary Space Complexity: O(n²)

### Drawback

Although this approach produces the correct
rotation, it violates the in-place requirement.

It is useful for understanding index mapping,
but it is not a valid final solution for
the original problem constraints.

---

## Approach 2: In-place Transpose + Row Reversal

### My Optimized Solution

```java
class Solution {
    public void rotate(int[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        // Step 1: In-place transpose
        for(int i = 0; i < row; i++){
            for(int j = i + 1; j < col; j++){

                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for(int i = 0; i < row; i++){

            int left = 0;
            int right = col - 1;

            while(left < right){

                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }
}
```

---

## Algorithm

### Step 1: Transpose the Matrix

Convert rows into columns and columns into rows.

Swap:

matrix[i][j] with matrix[j][i]

Process only the upper triangular elements.

### Step 2: Reverse Each Row

For every row:

1. Initialize left = 0.
2. Initialize right = col - 1.
3. Swap the left and right elements.
4. Increment left.
5. Decrement right.
6. Continue until left >= right.

The final matrix represents a 90-degree
clockwise rotation.

---

## Complete Dry Run

### Original Matrix

```text
1  2  3
4  5  6
7  8  9
```

### Phase 1: In-place Transpose

#### Iteration 1

i = 0
j = 1

Swap matrix[0][1] and matrix[1][0].

Swap 2 and 4.

```text
1  4  3
2  5  6
7  8  9
```

#### Iteration 2

i = 0
j = 2

Swap matrix[0][2] and matrix[2][0].

Swap 3 and 7.

```text
1  4  7
2  5  6
3  8  9
```

#### Iteration 3

i = 1
j = 2

Swap matrix[1][2] and matrix[2][1].

Swap 6 and 8.

```text
1  4  7
2  5  8
3  6  9
```

Transpose completed.

### Phase 2: Reverse Each Row

#### Row 0

left = 0
right = 2

Swap 1 and 7.

```text
7  4  1
2  5  8
3  6  9
```

#### Row 1

Reset left = 0 and right = 2.

Swap 2 and 8.

```text
7  4  1
8  5  2
3  6  9
```

#### Row 2

Reset left = 0 and right = 2.

Swap 3 and 9.

```text
7  4  1
8  5  2
9  6  3
```

Final rotation completed.

---

## Why Does Transpose + Reverse Work?

Consider an element at position:

(i, j)

After transposition, it moves to:

(j, i)

After reversing the corresponding row,
the column index changes from i to n - 1 - i.

Therefore, the final position becomes:

(j, n - 1 - i)

This is exactly the mathematical index mapping
for a 90-degree clockwise rotation.

---

## Mistakes I Made While Solving

### Mistake 1: Incorrect Temporary Variable

Initially:

```java
int temp[i][j] = matrix[i][j];
```

This is not a valid Java variable declaration.

A single integer variable is sufficient
because we are swapping two individual elements.

Correct:

```java
int temp = matrix[i][j];
```

### Mistake 2: Incomplete Swapping

Initially, I attempted to change only one element.

Correct swapping requires three statements:

```java
int temp = matrix[i][j];
matrix[i][j] = matrix[j][i];
matrix[j][i] = temp;
```

### Mistake 3: Starting the Inner Loop from Zero

Incorrect:

```java
for(int j = 0; j < col; j++)
```

This processes both:

(i, j)
(j, i)

Therefore, every non-diagonal pair gets swapped
twice, restoring the original matrix.

Correct:

```java
for(int j = i + 1; j < col; j++)
```

This processes only the upper triangular elements.

### Mistake 4: Confusing Rows with Elements

Initially:

```java
matrix[left] = matrix[right];
```

In a Java 2D array:

matrix[i] represents an entire row.

matrix[i][j] represents an individual element.

The above statement replaces a row reference
instead of swapping elements within a row.

Correct:

```java
int temp = matrix[i][left];
matrix[i][left] = matrix[i][right];
matrix[i][right] = temp;
```

### Mistake 5: Not Traversing Every Row

A separate outer loop is required to reverse
each row of the matrix.

The left and right pointers must be initialized
again for every row.

```java
for(int i = 0; i < row; i++){

    int left = 0;
    int right = col - 1;

    // Reverse the current row
}
```

---

## Approach 3: Layer-by-Layer Rotation

Another in-place approach is to rotate four
corresponding elements simultaneously.

Instead of performing transpose and reversal
separately, we rotate each square layer directly.

### Java Code

```java
class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length;

        for(int layer = 0; layer < n / 2; layer++){

            int first = layer;
            int last = n - 1 - layer;

            for(int i = first; i < last; i++){

                int offset = i - first;

                // Save top
                int top = matrix[first][i];

                // Left to top
                matrix[first][i] =
                    matrix[last - offset][first];

                // Bottom to left
                matrix[last - offset][first] =
                    matrix[last][last - offset];

                // Right to bottom
                matrix[last][last - offset] =
                    matrix[i][last];

                // Top to right
                matrix[i][last] = top;
            }
        }
    }
}
```

### Complexity

- Time Complexity: O(n²)
- Auxiliary Space Complexity: O(1)

### Comparison

The layer-by-layer approach is also optimal.

However, transpose followed by row reversal
is generally easier to understand, remember,
implement and explain during an interview.

---

## Complexity Analysis

### Transposition

Number of swaps:

n(n - 1) / 2

Time Complexity: O(n²)

### Row Reversal

Each row requires floor(n / 2) swaps.

Total swaps:

n * floor(n / 2)

Time Complexity: O(n²)

### Overall Complexity

O(n²) + O(n²) = O(n²)

Only temporary integer variables are used.

Auxiliary Space Complexity: O(1)

| Approach | Time | Auxiliary Space | In-place |
|----------|------|-----------------|----------|
| Additional Matrix | O(n²) | O(n²) | No |
| Transpose + Reverse | O(n²) | O(1) | Yes |
| Layer Rotation | O(n²) | O(1) | Yes |

---

## Important Matrix Rotation Patterns

### Original Matrix

```text
1 2 3
4 5 6
7 8 9
```

### 90-Degree Clockwise

Transpose + Reverse each row

```text
7 4 1
8 5 2
9 6 3
```

Index Mapping:

(i, j) -> (j, n - 1 - i)

### 90-Degree Anticlockwise

Transpose + Reverse each column

```text
3 6 9
2 5 8
1 4 7
```

Index Mapping:

(i, j) -> (n - 1 - j, i)

### 180-Degree Rotation

Reverse each row + Reverse row order

```text
9 8 7
6 5 4
3 2 1
```

Index Mapping:

(i, j) -> (n - 1 - i, n - 1 - j)

### 360-Degree Rotation

The matrix returns to its original position.

---

## Edge Cases

### Single Element Matrix

Input:
[[1]]

Output:
[[1]]

### 2 x 2 Matrix

Input:
[[1,2],[3,4]]

Output:
[[3,1],[4,2]]

### Duplicate Elements

Input:
[[1,1],[1,1]]

Output:
[[1,1],[1,1]]

### Negative Elements

Input:
[[-1,-2],[-3,-4]]

Output:
[[-3,-1],[-4,-2]]

### Odd-Sized Matrix

The center element remains unchanged.

### Even-Sized Matrix

There is no single fixed center element.

---

# Interview Questions and Answers

## Q1. What is the second largest distinct element?

It is the greatest element in an array that is
strictly smaller than the largest element.

## Q2. Can we find the second largest without sorting?

Yes. We can maintain largest and secondLargest
during a single traversal of the array.

## Q3. Why do we use Integer.MIN_VALUE?

It provides an initial value smaller than every
positive integer in the given problem.

However, it can conflict with actual data in
unrestricted integer arrays.

## Q4. Why do we preserve the previous largest?

When a new largest element is found, the previous
largest becomes the second largest distinct element.

## Q5. Why is arr[i] != largest required?

It prevents duplicate maximum elements from being
considered as the second largest distinct element.

## Q6. Can we use a HashSet?

Yes. A HashSet can remove duplicates, after which
we can find the two largest distinct values.

However, it requires additional memory and is
unnecessary for this problem.

## Q7. Is two-pass traversal O(2n)?

The exact number of iterations may be approximately
2n, but asymptotic complexity ignores constants.

Therefore, it is O(n).

## Q8. Does the single-pass approach modify the array?

No. It only reads elements and updates variables.

## Q9. Can the algorithm handle negative numbers?

Yes, except for the sentinel limitation when the
actual second largest is Integer.MIN_VALUE.

## Q10. What happens when all elements are equal?

There is no second largest distinct element,
so the algorithm returns -1.

## Q11. What is a matrix transpose?

Transposition exchanges rows and columns.

An element at position (i, j) moves to (j, i).

## Q12. Why do we start j from i + 1?

To process only the upper triangular elements
and prevent swapping the same pair twice.

## Q13. Why are diagonal elements unchanged?

For diagonal elements, i == j.

Swapping matrix[i][i] with itself has no effect.

## Q14. What is an in-place algorithm?

An algorithm that modifies the existing input
using constant auxiliary space in this context.

## Q15. Why is Rotate Image an in-place problem?

The problem explicitly requires modifying the
original matrix without allocating another matrix.

## Q16. What does matrix[i] represent in Java?

It represents the reference to the ith row,
which is a one-dimensional integer array.

## Q17. What does matrix[i][j] represent?

It represents the individual integer located
at row i and column j.

## Q18. Why are left and right declared inside the loop?

Every row needs fresh pointers starting at its
first and last column.

## Q19. Why is the condition left < right?

Once the pointers meet or cross, all required
pairs have already been swapped.

## Q20. Can we use left <= right?

Yes, but it performs an unnecessary self-swap
for the middle element of an odd-length row.

## Q21. Why is the rotate method void?

The original matrix is modified directly.

There is no requirement to return a new matrix.

## Q22. Does Java pass arrays by reference?

Java is always pass-by-value.

For arrays, the copied value is a reference
to the same array object.

Therefore, element modifications are visible
to the caller.

## Q23. Why is matrix = result insufficient?

Reassigning the local reference does not change
the caller's original array reference.

We must modify the original array elements.

## Q24. Can we use the same in-place transpose
for a rectangular matrix?

No. This implementation assumes a square matrix.

A rectangular matrix changes its dimensions
after transposition.

## Q25. Why is the overall complexity O(n²)?

Transposition takes O(n²) time and reversing
all rows also takes O(n²) time.

These operations execute sequentially.

Therefore:

O(n²) + O(n²) = O(n²)

## Q26. Can we solve Rotate Image in O(n) time?

Not in general when n is the matrix dimension.

There are n² elements, and a general rotation
requires moving a quadratic number of elements.

## Q27. How can we rotate anticlockwise?

Transpose the matrix and reverse each column.

## Q28. What happens after four clockwise rotations?

The matrix returns to its original arrangement.

## Q29. Is layer-by-layer rotation better?

Both layer rotation and transpose-plus-reversal
have O(n²) time and O(1) auxiliary space.

Layer rotation moves elements directly, while
transpose-plus-reversal is easier to implement.

## Q30. What is the main learning from both problems?

Correctly preserving values before overwriting
them is essential.

Both algorithms depend on careful variable
updates and correct swapping operations.

---

# Real-World Applications

## Second Largest Element

- Finding the second-highest distinct score.
- Identifying runner-up rankings.
- Finding the second-highest distinct salary.
- Comparing product prices.
- Analyzing numerical sensor readings.
- Finding alternative maximum candidates.

## Rotate Image

- Image processing applications.
- Photo editing software.
- Computer graphics.
- Game board rotation.
- Computer vision preprocessing.
- Rotating grid-based representations.
- Matrix transformations in scientific computing.

---

# Concepts Revised

- Array Traversal
- Single Pass Algorithms
- Duplicate Handling
- Sentinel Values
- Variable Update Order
- 2D Array Indexing
- Matrix Transposition
- Upper Triangular Matrix
- Lower Triangular Matrix
- Swapping
- Two Pointer Approach
- In-place Algorithms
- Java Pass-by-Value
- Time Complexity
- Auxiliary Space Complexity

---

# Quick Revision

## Second Largest Element

```text
New largest found:
    secondLargest = largest
    largest = current

Otherwise:
    Update secondLargest only if current
    is different from largest and greater
    than secondLargest.
```

Time: O(n)
Auxiliary Space: O(1)

## Rotate Image

```text
90-degree clockwise rotation:

Step 1: Transpose
Step 2: Reverse each row

Transpose:
    Swap matrix[i][j] and matrix[j][i]
    Start j from i + 1

Reverse:
    left = 0
    right = n - 1
    Swap until left >= right
```

Time: O(n²)
Auxiliary Space: O(1)

---

# Related Problems

| Problem | Platform |
|---------|----------|
| Third Maximum Number (414) | LeetCode |
| Kth Largest Element in an Array (215) | LeetCode |
| Transpose Matrix (867) | LeetCode |
| Spiral Matrix (54) | LeetCode |
| Spiral Matrix II (59) | LeetCode |
| Matrix Diagonal Sum (1572) | LeetCode |
| Flipping an Image (832) | LeetCode |
| Set Matrix Zeroes (73) | LeetCode |
| Determine Whether Matrix Can Be Obtained By Rotation (1886) | LeetCode |

---

# Today's Learning

Today, I solved two array-based problems.

The first problem taught me the importance of
preserving previous values before updating
variables and handling duplicate elements.

The second problem helped me combine matrix
transposition with the Two Pointer Approach
to achieve an efficient in-place rotation.

I also identified mistakes related to swapping,
2D array indexing, and pointer initialization.

My focus is not only on solving problems but
also on understanding the internal logic,
analyzing mistakes, and improving my ability
to write solutions independently.

---

# Tomorrow's Revision Plan

- Maximum Subarray (LeetCode 53)
- First Non-Repeating Character
- Longest Substring Without Repeating Characters
  (LeetCode 3)

---

# Challenge Progress

Day 88/100 Completed

Progress: 88%
Remaining Days: 12

GitHub:
https://github.com/Bharat-Singh97/JAVA-WorkSpace

Keep Learning. Keep Coding. Stay Consistent.

#100DaysOfCode #Java #DSA #Arrays #Matrix
#TwoPointers #LeetCode #GeeksforGeeks
