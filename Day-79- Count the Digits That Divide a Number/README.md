# Day 79 – Count the Digits That Divide a Number

## Problem Information

- LeetCode Problem: 2520
- Difficulty: Easy
- Language: Java
- Topic: Mathematics, Loops, Modulo Operator

## Problem Link

https://leetcode.com/problems/count-the-digits-that-divide-a-number/

---

## Problem Statement

Given an integer num, return the number of its digits
that divide num completely without leaving a remainder.

A digit divides the number if:

num % digit == 0

Repeated digits must be counted separately.

---

## Examples

### Example 1

Input: num = 7
Output: 1

Explanation:

7 % 7 = 0

Therefore, count = 1.

### Example 2

Input: num = 121
Output: 2

Explanation:

121 % 1 = 0
121 % 2 = 1
121 % 1 = 0

Therefore, count = 2.

### Example 3

Input: num = 1248
Output: 4

Explanation:

1248 % 1 = 0
1248 % 2 = 0
1248 % 4 = 0
1248 % 8 = 0

Therefore, count = 4.

---

## Constraints

- 1 <= num <= 10^9
- num does not contain digit zero.

---

## Basic Mathematical Concepts

### 1. Extracting the Last Digit

```java
int lastDigit = num % 10;
```

Example:

123 % 10 = 3

### 2. Removing the Last Digit

```java
num /= 10;
```

Example:

123 / 10 = 12

Java integer division removes the fractional part.

### 3. Checking Divisibility

```java
original % lastDigit == 0
```

If the remainder is zero, the digit divides
the original number completely.

---

## Approach 1: Brute Force – String Conversion

### Algorithm

1. Convert the number into a String.
2. Traverse every character.
3. Convert each character into an integer digit.
4. Check whether the digit divides the original number.
5. Increment the count if the remainder is zero.
6. Return the count.

### Java Code

```java
class Solution {
    public int countDigits(int num) {

        String str = String.valueOf(num);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            int digit = str.charAt(i) - '0';

            if (num % digit == 0) {
                count++;
            }
        }

        return count;
    }
}
```

### Why subtract '0'?

Characters are represented using numeric character codes.

'3' - '0' = 51 - 48 = 3

Therefore, subtracting '0' converts a numeric
character into its corresponding integer value.

### Dry Run

Input: num = 123

str = "123"
count = 0

| Iteration | Character | Digit | Remainder | Count |
|-----------|-----------|-------|-----------|-------|
| 1 | '1' | 1 | 123 % 1 = 0 | 1 |
| 2 | '2' | 2 | 123 % 2 = 1 | 1 |
| 3 | '3' | 3 | 123 % 3 = 0 | 2 |

Output: 2

### Complexity Analysis

Let d be the number of digits.

- Time Complexity: O(d) = O(log n)
- Auxiliary Space Complexity: O(d) = O(log n)

The String requires additional memory.

---

## Approach 2: Optimized Mathematical Approach

### Intuition

Instead of converting the number into a String,
we can extract each digit mathematically using
the modulo and division operators.

However, modifying num during traversal changes
its original value.

Therefore, we must preserve the original number
in a separate variable.

### Algorithm

1. Initialize count = 0.
2. Store the original number.
3. Run a while loop until num becomes zero.
4. Extract the last digit using num % 10.
5. Check original % lastDigit == 0.
6. Increment count if the condition is true.
7. Remove the last digit using num /= 10.
8. Return count.

### Java Code

```java
class Solution {
    public int countDigits(int num) {

        int count = 0;
        int original = num;

        while (num > 0) {

            int lastDigit = num % 10;

            if (original % lastDigit == 0) {
                count++;
            }

            num /= 10;
        }

        return count;
    }
}
```

---

## Detailed Dry Run

Input: num = 123

Initially:

original = 123
num = 123
count = 0

### Iteration 1

num = 123

lastDigit = 123 % 10 = 3

original % lastDigit
= 123 % 3
= 0

count = 1

num = 123 / 10 = 12

### Iteration 2

num = 12

lastDigit = 12 % 10 = 2

original % lastDigit
= 123 % 2
= 1

count remains 1.

num = 12 / 10 = 1

### Iteration 3

num = 1

lastDigit = 1 % 10 = 1

original % lastDigit
= 123 % 1
= 0

count = 2

num = 1 / 10 = 0

### Loop Terminates

num = 0

Return count = 2

### Dry Run Table

| Iteration | Original | num | Digit | Remainder | Count |
|-----------|----------|-----|-------|-----------|-------|
| 1 | 123 | 123 | 3 | 0 | 1 |
| 2 | 123 | 12 | 2 | 1 | 1 |
| 3 | 123 | 1 | 1 | 0 | 2 |

Final Output: 2

---

## Mistake in My Initial Approach

Initially, I wrote:

```java
class Solution {
    public int countDigits(int num) {

        int count = 0;

        while (num > 0) {

            int lastDigit = num % 10;

            if (num % lastDigit == 0) {
                count++;
            }

            num /= 10;
        }

        return count;
    }
}
```

### Why Does This Code Fail?

The variable num changes after every iteration.

Therefore, the condition:

```java
num % lastDigit == 0
```

checks divisibility using the modified number
instead of the original number.

### Incorrect Dry Run

Input: num = 123

| Iteration | num | Digit | Remainder | Count |
|-----------|-----|-------|-----------|-------|
| 1 | 123 | 3 | 123 % 3 = 0 | 1 |
| 2 | 12 | 2 | 12 % 2 = 0 | 2 |
| 3 | 1 | 1 | 1 % 1 = 0 | 3 |

Incorrect Output: 3

Expected Output: 2

### Solution

Preserve the original number:

```java
int original = num;
```

Use the original number for divisibility:

```java
if (original % lastDigit == 0) {
    count++;
}
```

This ensures that every digit is checked
against the same original number.

---

## What If the Number Contains Zero?

The original problem guarantees that num
does not contain digit zero.

However, if zero is allowed, this condition:

```java
original % lastDigit == 0
```

may throw:

ArithmeticException: / by zero

### Generalized Approach

```java
class Solution {
    public int countDigits(int num) {

        int original = num;
        int count = 0;

        while (num > 0) {

            int lastDigit = num % 10;

            if (lastDigit != 0 &&
                original % lastDigit == 0) {

                count++;
            }

            num /= 10;
        }

        return count;
    }
}
```

### Why Use Short-Circuit AND?

```java
lastDigit != 0 && original % lastDigit == 0
```

If lastDigit is zero, the first condition
becomes false.

Java does not evaluate the second condition.

Therefore, modulo by zero is avoided.

This generalized version assumes non-negative input.

---

## Complexity Analysis

Let d be the number of digits in num.

d = floor(log10(num)) + 1

### Time Complexity: O(log n)

The number is divided by 10 in each iteration.

Example:

12345 -> 1234 -> 123 -> 12 -> 1 -> 0

The loop executes once for every digit.

### Auxiliary Space Complexity: O(1)

Only a fixed number of integer variables are used.

No String, Array, HashMap or additional
collection is required.

---

## Comparison of Approaches

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| String Conversion | O(log n) | O(log n) |
| Mathematical | O(log n) | O(1) |

The mathematical approach is preferred because
it avoids unnecessary additional memory.

---

## Edge Cases

| Input | Expected Output | Explanation |
|-------|-----------------|-------------|
| 1 | 1 | Single digit |
| 7 | 1 | Single digit |
| 11 | 2 | Repeated digits |
| 121 | 2 | Some digits divide the number |
| 123 | 2 | Original number preservation |
| 1248 | 4 | All digits divide the number |
| 999 | 3 | Repeated divisible digits |
| 23 | 0 | No digit divides the number |
| 111111111 | 9 | Multiple repeated digits |

---

## Important Concepts Learned

- Mathematical digit extraction
- Modulo operator
- Integer division
- While loop
- Original value preservation
- Divisibility checking
- Short-circuit evaluation
- ArithmeticException
- String to integer character conversion
- Space complexity optimization
- Understanding problem constraints

---

## Interview Questions and Answers

### Q1. How do you extract the last digit?

Using the modulo operator.

```java
int digit = num % 10;
```

### Q2. How do you remove the last digit?

Using integer division.

```java
num /= 10;
```

### Q3. Why do we preserve the original number?

Because num changes during digit extraction,
but divisibility must be checked against
the original number.

### Q4. Why is the time complexity O(log n)?

Because the number is divided by 10 during
each iteration.

The number of iterations equals the number
of digits.

### Q5. Why is auxiliary space O(1)?

Because we use only a fixed number of variables.

### Q6. What happens if a digit is zero?

Modulo by zero throws ArithmeticException.

### Q7. Why is a zero check not required
in the original problem?

Because the constraints guarantee that
the input contains no zero digits.

### Q8. Are repeated digits counted separately?

Yes. Every digit occurrence is considered.

Example:

111 -> Output: 3

### Q9. Can we solve this problem using Strings?

Yes, but String conversion requires
O(log n) additional space.

### Q10. Is the mathematical approach optimal?

Yes, in terms of asymptotic time and auxiliary
space for examining all digits individually.

### Q11. What is the difference between % and /?

% returns the remainder.

Example:

123 % 10 = 3

/ performs division.

Example:

123 / 10 = 12

### Q12. What is short-circuit evaluation?

In a logical AND expression, Java does not
evaluate the second condition if the first
condition is false.

This helps prevent modulo by zero.

### Q13. Does the order of digit traversal matter?

No. We only need to count qualifying digits.

Both left-to-right and right-to-left
traversal produce the same count.

### Q14. Does modifying num modify the caller's variable?

No. Java passes primitive values by value.

The method receives a copy of the integer.

### Q15. Can we solve this using recursion?

Yes. However, recursion requires additional
call stack space proportional to the number
of digits.

---

## Related LeetCode Problems

1. Palindrome Number – 9
2. Reverse Integer – 7
3. Add Digits – 258
4. Happy Number – 202
5. Subtract the Product and Sum of Digits – 1281
6. Sum of Digits of String After Convert – 1945
7. Difference Between Element Sum and Digit Sum – 2535
8. Find Numbers with Even Number of Digits – 1295

---

## Quick Revision

Extract digit:

num % 10

Remove digit:

num / 10

Check divisibility:

original % digit == 0

Prevent division by zero:

digit != 0

Time Complexity: O(log n)

Auxiliary Space Complexity: O(1)

---

## Key Takeaway

Whenever a mathematical problem requires
modifying a number while comparing its digits
with the original number, always preserve
the original value before starting traversal.

---

## Progress

Day 79 of 100 Days of Code

Language: Java

Difficulty: Easy

Approach: Optimized Mathematics

GitHub:
https://github.com/Bharat-Singh97/JAVA-WorkSpace
