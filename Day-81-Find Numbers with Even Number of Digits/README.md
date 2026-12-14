# Day 81 – Mathematics and Array Problems

## 100 Days of Code – Java DSA

Today, I practiced two mathematics-based problems
to strengthen my understanding of arrays, digit
manipulation, nested loops and variable scope.

## Problems Covered

| Problem | LeetCode | Difficulty |
|---------|----------|------------|
| Difference Between Element Sum and Digit Sum | 2535 | Easy |
| Find Numbers with Even Number of Digits | 1295 | Easy |

---

# Problem 1: Difference Between Element Sum and Digit Sum

## Problem Information

- LeetCode: 2535
- Difficulty: Easy
- Language: Java
- Topics: Array, Mathematics, Digit Extraction

## Problem Link

https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/

## Problem Statement

Given an array nums consisting of positive integers,
calculate the absolute difference between:

1. Element Sum: Sum of all array elements.
2. Digit Sum: Sum of all individual digits.

Formula:

Result = |Element Sum - Digit Sum|

## Example 1

Input: nums = [1, 15, 6, 3]

Element Sum = 1 + 15 + 6 + 3 = 25

Digit Sum = 1 + 1 + 5 + 6 + 3 = 16

Output = |25 - 16| = 9

## Example 2

Input: nums = [1, 2, 3, 4]

Element Sum = 10

Digit Sum = 10

Output: 0

## Constraints

- 1 <= nums.length <= 2000
- 1 <= nums[i] <= 2000

---

## Approach 1: String Conversion

### Intuition

Convert each array element into a String and
calculate the sum of its individual digits.

### Java Code

```java
class Solution {
    public int differenceOfSum(int[] nums) {

        int sum = 0;
        int digitSum = 0;

        for (int num : nums) {

            sum += num;

            String str = String.valueOf(num);

            for (int i = 0; i < str.length(); i++) {
                digitSum += str.charAt(i) - '0';
            }
        }

        return Math.abs(sum - digitSum);
    }
}
```

### Dry Run

Input: [1, 15, 6, 3]

| Element | String | Digit Sum | Total Sum | Total Digit Sum |
|---------|--------|-----------|-----------|-----------------|
| 1 | "1" | 1 | 1 | 1 |
| 15 | "15" | 6 | 16 | 7 |
| 6 | "6" | 6 | 22 | 13 |
| 3 | "3" | 3 | 25 | 16 |

Result = 25 - 16 = 9

### Complexity

- Time: O(N × D)
- Auxiliary Space: O(D)

N = Number of elements
D = Maximum number of digits

---

## Approach 2: Mathematical Approach – My Original Code

```java
class Solution {
    public int differenceOfSum(int[] nums) {

        int sum = 0;
        int digitSum = 0;

        for(int i = 0; i < nums.length; i++){

            sum += nums[i]; 
            while(nums[i] > 0){
                int lastDigit = nums[i] % 10;
                digitSum +=lastDigit;
                nums[i] /= 10;
            }  
        }

        return Math.abs(sum - digitSum);
    }
}
```

## Issue in My Original Code

The solution returns the correct result.

However, the following statement modifies the
original array:

```java
nums[i] /= 10;
```

Example:

Original array:

[1, 15, 6, 3]

After method execution:

[0, 0, 0, 0]

Returned result: 9

Although the result is correct, the input array
has been unnecessarily modified.

This is an unwanted side effect when the caller
expects the original array to remain unchanged.

---

## Approach 3: Improved Indexed For Loop

### Solution

Copy the array element into a local variable
before extracting its digits.

```java
class Solution {
    public int differenceOfSum(int[] nums) {

        int sum = 0;
        int digitSum = 0;

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];

            sum += num;

            while (num > 0) {

                int lastDigit = num % 10;

                digitSum += lastDigit;

                num /= 10;
            }
        }

        return Math.abs(sum - digitSum);
    }
}
```

Now only the local variable is modified.

The original array remains unchanged.

### Complexity

- Time: O(N × D)
- Auxiliary Space: O(1)

---

## Approach 4: Optimized Enhanced For Loop

### Intuition

An enhanced for loop copies each primitive
integer value into a local variable.

Modifying that local variable does not change
the original array element.

### Java Code

```java
class Solution {
    public int differenceOfSum(int[] nums) {

        int sum = 0;
        int digitSum = 0;

        for (int num : nums) {

            sum += num;

            while (num > 0) {

                int lastDigit = num % 10;

                digitSum += lastDigit;

                num /= 10;
            }
        }

        return sum - digitSum;
    }
}
```

## Detailed Dry Run

Input: nums = [1, 15, 6, 3]

Initially:

sum = 0
digitSum = 0

### Element 1

num = 1

sum = 0 + 1 = 1

lastDigit = 1 % 10 = 1

digitSum = 0 + 1 = 1

num = 1 / 10 = 0

### Element 15

num = 15

sum = 1 + 15 = 16

First iteration:

lastDigit = 15 % 10 = 5

digitSum = 1 + 5 = 6

num = 15 / 10 = 1

Second iteration:

lastDigit = 1 % 10 = 1

digitSum = 6 + 1 = 7

num = 1 / 10 = 0

### Element 6

sum = 16 + 6 = 22

digitSum = 7 + 6 = 13

### Element 3

sum = 22 + 3 = 25

digitSum = 13 + 3 = 16

Final Result:

25 - 16 = 9

Original array:

[1, 15, 6, 3]

The array remains unchanged.

---

## Why Is Math.abs() Unnecessary?

For every positive integer, its numerical value
is greater than or equal to the sum of its digits.

Consider a three-digit number:

num = 100a + 10b + c

Digit Sum = a + b + c

Difference:

num - Digit Sum

= 100a + 10b + c - a - b - c

= 99a + 9b

Since all digits are non-negative, the difference
cannot be negative.

The same reasoning applies to numbers with
any number of digits.

Therefore:

```java
return sum - digitSum;
```

is sufficient under the given constraints.

Using Math.abs() is also correct.

---

## Approach 5: Recursion

### Intuition

Calculate the digit sum of each number using
a recursive helper method.

### Java Code

```java
class Solution {
    public int differenceOfSum(int[] nums) {

        int sum = 0;
        int digitSum = 0;

        for (int num : nums) {

            sum += num;

            digitSum += calculateDigitSum(num);
        }

        return sum - digitSum;
    }

    private int calculateDigitSum(int num) {

        if (num == 0) {
            return 0;
        }

        return num % 10
             + calculateDigitSum(num / 10);
    }
}
```

### Recursive Dry Run

```text
calculateDigitSum(123)

= 3 + calculateDigitSum(12)

= 3 + 2 + calculateDigitSum(1)

= 3 + 2 + 1 + calculateDigitSum(0)

= 3 + 2 + 1 + 0

= 6
```

### Complexity

- Time: O(N × D)
- Auxiliary Space: O(D)

Recursive calls consume stack memory.

---

## Complexity Comparison

| Approach | Time | Auxiliary Space | Modifies Input |
|----------|------|-----------------|----------------|
| String Conversion | O(N × D) | O(D) | No |
| Original Solution | O(N × D) | O(1) | Yes |
| Improved Indexed Loop | O(N × D) | O(1) | No |
| Enhanced For Loop | O(N × D) | O(1) | No |
| Recursion | O(N × D) | O(D) | No |

Since the maximum number of digits is four,
the iterative solutions also have O(N) time
complexity under the given constraints.

Recommended Approach: Enhanced For Loop

---

## Edge Cases

| Input | Element Sum | Digit Sum | Output |
|-------|-------------|-----------|--------|
| [1] | 1 | 1 | 0 |
| [1,2,3,4] | 10 | 10 | 0 |
| [10] | 10 | 1 | 9 |
| [12,34,56] | 102 | 21 | 81 |
| [100,200,300] | 600 | 6 | 594 |
| [2000] | 2000 | 2 | 1998 |
| [99,99] | 198 | 36 | 162 |

---

## Interview Questions – Problem 1

### Q1. Is Java pass-by-value?

Yes. Java is always pass-by-value.

For arrays and objects, a copy of the reference
is passed to the method.

### Q2. Why does modifying nums[i] affect the caller?

Both references point to the same array object.

Modifying an array element changes that object.

### Q3. Why does modifying num not change the array?

The enhanced for-loop variable contains a copy
of the primitive integer value.

### Q4. What is a side effect?

A side effect occurs when an operation changes
state outside its local computation.

Modifying an input array is an example.

### Q5. Is Math.abs() necessary?

No. Under the positive integer constraints,
element sum cannot be smaller than digit sum.

### Q6. Does a nested loop always mean O(N²)?

No.

The outer loop processes N elements, while the
inner loop processes D digits.

Therefore, complexity is O(N × D).

### Q7. Can both sums be calculated in one traversal?

Yes. Calculate the digit sum of each element
inside the outer loop.

### Q8. Can enhanced for loops modify objects?

Yes. A copied object reference still refers
to the same object.

However, reassigning the loop variable does
not replace the original array element.

---

# Problem 2: Find Numbers with Even Number of Digits

## Problem Information

- LeetCode: 1295
- Difficulty: Easy
- Language: Java
- Topics: Array, Mathematics, Digit Counting

## Problem Link

https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

## Problem Statement

Given an array of positive integers, return
the number of elements containing an even
number of digits.

## Example 1

Input: nums = [12,345,2,6,7896]

12   -> 2 digits -> Even
345  -> 3 digits -> Odd
2    -> 1 digit  -> Odd
6    -> 1 digit  -> Odd
7896 -> 4 digits -> Even

Output: 2

## Example 2

Input: nums = [555,901,482,1771]

Only 1771 contains an even number of digits.

Output: 1

## Constraints

- 1 <= nums.length <= 500
- 1 <= nums[i] <= 100000

---

## Approach 1: String Conversion

### Java Code

```java
class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for (int num : nums) {

            String str = String.valueOf(num);

            if (str.length() % 2 == 0) {
                count++;
            }
        }

        return count;
    }
}
```

### Complexity

- Time: O(N × D)
- Auxiliary Space: O(D)

---

## Approach 2: Mathematical Digit Counting

### My Initial Code

```java
class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;
        int digit = 0;

        for(int num : nums){

            while(num > 0) {

                int lastDigit = num % 10;
                digit++;

                num/=10;
            }

            if(digit % 2 == 0){
                count++;
            } 
        }

        return count;
    }
}
```

## Logical Error

The digit counter is initialized outside
the outer loop.

```java
int digit = 0;
```

Therefore, digits accumulate across multiple
array elements instead of resetting for
each new number.

### Incorrect Dry Run

Input: [1,2,3,4]

| Number | Actual Digits | Accumulated Digits | Count |
|--------|---------------|--------------------|-------|
| 1 | 1 | 1 | 0 |
| 2 | 1 | 2 | 1 |
| 3 | 1 | 3 | 1 |
| 4 | 1 | 4 | 2 |

Incorrect Output: 2

Expected Output: 0

### Solution

Initialize the digit counter inside the
outer loop.

---

## My Corrected Code

```java
class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for(int num : nums){

            int digit = 0;

            while(num > 0) {

                int lastDigit = num % 10;
                digit++;

                num/=10;
            }

            if(digit % 2 == 0){
                count++;
            }
        }

        return count;
    }
}
```

The corrected solution now resets the
digit counter for every array element.

---

## Further Optimization

The following statement is unnecessary:

```java
int lastDigit = num % 10;
```

We only need the number of digits, not
the actual digit values.

Therefore, integer division is sufficient.

## Final Optimized Mathematical Code

```java
class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for (int num : nums) {

            int digit = 0;

            while (num > 0) {

                digit++;

                num /= 10;
            }

            if (digit % 2 == 0) {
                count++;
            }
        }

        return count;
    }
}
```

## Detailed Dry Run

Input: [12,345,2,6,7896]

Initially:

count = 0

### Element 12

digit = 0

12 / 10 = 1
digit = 1

1 / 10 = 0
digit = 2

2 % 2 == 0

count = 1

### Element 345

digit = 0

345 -> 34 -> 3 -> 0

digit = 3

3 % 2 != 0

count = 1

### Element 2

digit = 0

2 -> 0

digit = 1

count = 1

### Element 6

digit = 0

6 -> 0

digit = 1

count = 1

### Element 7896

digit = 0

7896 -> 789 -> 78 -> 7 -> 0

digit = 4

4 % 2 == 0

count = 2

Final Output: 2

### Dry Run Table

| Element | Digit Count | Even Digits? | Total Count |
|---------|-------------|--------------|-------------|
| 12 | 2 | Yes | 1 |
| 345 | 3 | No | 1 |
| 2 | 1 | No | 1 |
| 6 | 1 | No | 1 |
| 7896 | 4 | Yes | 2 |

### Complexity

- Time: O(N × D)
- Auxiliary Space: O(1)

---

## Approach 3: Logarithmic Approach

### Mathematical Formula

Number of digits in a positive integer:

digits = floor(log10(num)) + 1

Example:

num = 345

log10(345) = approximately 2.5378

digits = 2 + 1 = 3

### Java Code

```java
class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for (int num : nums) {

            int digits = (int) Math.log10(num) + 1;

            if (digits % 2 == 0) {
                count++;
            }
        }

        return count;
    }
}
```

### Dry Run

| Number | log10 Approximation | Digits | Count |
|--------|---------------------|--------|-------|
| 12 | 1.079 | 2 | 1 |
| 345 | 2.538 | 3 | 1 |
| 2 | 0.301 | 1 | 1 |
| 6 | 0.778 | 1 | 1 |
| 7896 | 3.897 | 4 | 2 |

### Complexity

- Time: O(N)
- Auxiliary Space: O(1)

Assuming constant-time logarithm operations
on fixed-width numbers.

### Limitation

Logarithms use floating-point arithmetic.

For generalized numerical problems, precision
and invalid inputs should be considered.

---

## Approach 4: Range-Based Optimized Approach

### Intuition

The problem guarantees that:

1 <= nums[i] <= 100000

Therefore, the possible even digit counts
are 2, 4 and 6.

### Numerical Ranges

| Range | Number of Digits | Valid |
|-------|------------------|-------|
| 1–9 | 1 | No |
| 10–99 | 2 | Yes |
| 100–999 | 3 | No |
| 1000–9999 | 4 | Yes |
| 10000–99999 | 5 | No |
| 100000 | 6 | Yes |

### Java Code

```java
class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for (int num : nums) {

            if ((num >= 10 && num <= 99) ||
                (num >= 1000 && num <= 9999) ||
                 num == 100000) {

                count++;
            }
        }

        return count;
    }
}
```

### Dry Run

Input: [10,99,100,1000,100000]

| Number | Matching Range | Count |
|--------|----------------|-------|
| 10 | 10–99 | 1 |
| 99 | 10–99 | 2 |
| 100 | None | 2 |
| 1000 | 1000–9999 | 3 |
| 100000 | Six digits | 4 |

Output: 4

### Complexity

- Time: O(N)
- Auxiliary Space: O(1)

### Advantages

- No inner loop
- No String conversion
- No logarithmic calculations
- Constant number of comparisons per element

### Limitation

This implementation depends on the problem's
maximum allowed integer value.

For larger constraints, additional ranges
would be required.

---

## Complexity Comparison

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| String Conversion | O(N × D) | O(D) |
| Mathematical Counting | O(N × D) | O(1) |
| Logarithmic | O(N) | O(1) |
| Range-Based | O(N) | O(1) |

N = Number of elements

D = Maximum number of digits

Under the given constraints, D <= 6.

Therefore, all approaches have linear time
complexity with respect to the array length.

The range-based approach avoids the inner loop.

The mathematical approach is more flexible
and does not depend on hardcoded ranges.

---

## Edge Cases

| Input | Expected Output |
|-------|-----------------|
| [1] | 0 |
| [12] | 1 |
| [13] | 1 |
| [1,2,3,4] | 0 |
| [10,99] | 2 |
| [100,999] | 0 |
| [1000,9999] | 2 |
| [10000,99999] | 0 |
| [100000] | 1 |
| [12,345,2,6,7896] | 2 |

---

## Interview Questions – Problem 2

### Q1. Why initialize count outside the loop?

Because count stores the overall number of
elements satisfying the condition.

### Q2. Why initialize digit inside the loop?

Because each number requires an independent
digit count.

### Q3. What happens if digit is initialized outside?

The digit counter accumulates across elements,
which produces incorrect results.

### Q4. Is the modulo operator necessary?

No. We only need to count digits.

Repeated division by 10 is sufficient.

### Q5. How can we count digits without a loop?

Using:

```java
(int) Math.log10(num) + 1
```

for positive integers.

### Q6. Can we solve this without counting digits?

Yes. Use numerical ranges based on the
problem constraints.

### Q7. Is an even number the same as a number
with an even number of digits?

No.

13 is an odd number containing two digits.

Therefore, it satisfies the problem condition.

### Q8. Does num /= 10 modify the original array?

No, when num is a primitive local variable
received through an enhanced for loop.

### Q9. Which approach is more flexible?

Mathematical digit counting because it does
not require hardcoded numerical ranges.

### Q10. What if zero were allowed?

Zero contains one digit.

The current mathematical while-loop approach
would count zero digits.

A do-while loop or a separate zero check
would be required.

The original problem guarantees positive inputs.

---

# Combined Learning – Day 81

## 1. Variable Scope and Initialization

Variables storing overall results should
generally be initialized outside the outer loop.

Variables storing per-element results should
be reset for each new element.

Example:

```java
int totalCount = 0;

for (int num : nums) {

    int digitCount = 0;

    while (num > 0) {
        digitCount++;
        num /= 10;
    }

    if (digitCount % 2 == 0) {
        totalCount++;
    }
}
```

## 2. Digit Extraction vs Digit Counting

### Digit Extraction

```java
int digit = num % 10;
num /= 10;
```

Used when the actual digit value is required.

Examples:

- Sum of digits
- Product of digits
- Reverse a number
- Divisibility checking

### Digit Counting

```java
count++;
num /= 10;
```

Used when only the number of digits is required.

Modulo is unnecessary in this case.

## 3. Preserving Input Data

Avoid unnecessary input modification.

Incorrect when preservation is required:

```java
nums[i] /= 10;
```

Better:

```java
int num = nums[i];
num /= 10;
```

Or:

```java
for (int num : nums) {
    // Process the local variable
}
```

## 4. Understanding Nested Loop Complexity

```java
for (int num : nums) {

    while (num > 0) {
        num /= 10;
    }
}
```

Outer loop: N elements

Inner loop: At most D digits

Total time: O(N × D)

A nested loop does not automatically imply
O(N²) complexity.

---

## Concepts Learned

- Array traversal
- Enhanced for loop
- Nested loops
- Variable scope
- Variable initialization
- Primitive value copying
- Java pass-by-value
- Array references
- Mathematical digit extraction
- Digit counting
- Integer division
- Modulo operator
- Logarithmic mathematics
- Recursion
- Range-based optimization
- Avoiding unnecessary side effects
- Time and space complexity
- Edge case analysis

---

## Common Mistakes to Avoid

1. Modifying the original array unnecessarily.

2. Forgetting to reset per-element counters.

3. Using modulo when only digit counting
   is required.

4. Assuming every nested loop is O(N²).

5. Confusing even numbers with numbers
   containing even digits.

6. Ignoring numerical constraints.

7. Forgetting to divide the number by 10.

8. Using hardcoded ranges without checking
   the maximum allowed input.

---

## Related Problems

- LeetCode 9 – Palindrome Number
- LeetCode 7 – Reverse Integer
- LeetCode 258 – Add Digits
- LeetCode 202 – Happy Number
- LeetCode 2520 – Count the Digits That Divide a Number
- LeetCode 1281 – Subtract Product and Sum of Digits
- LeetCode 1945 – Sum of Digits of String After Convert

---

## Key Takeaway

A correct output does not necessarily mean
the implementation is ideal.

Efficient programming also requires:

- Correct variable initialization
- Appropriate variable scope
- Avoiding unnecessary operations
- Preserving input data when required
- Understanding problem constraints
- Selecting suitable algorithms

Today, I improved both solutions by identifying
and correcting implementation mistakes.

---

## Progress

Day: 81/100

Problems Practiced: 2

Language: Java

Topics: Mathematics and Arrays

Remaining Days: 19

GitHub:
https://github.com/Bharat-Singh97/JAVA-WorkSpace
