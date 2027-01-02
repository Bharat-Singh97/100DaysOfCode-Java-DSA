# 🏆 Day 100 - Reverse Integer

## 100 Days of Code - Java DSA Challenge

Author: Bharat Singh Panwar
Date: 02 January 2027
Day: 100/100
Difficulty: Medium
Platform: LeetCode
Problem Number: 7
Status: Challenge Completed

---

## 1. Problem Link

https://leetcode.com/problems/reverse-integer/

---

## 2. Problem Statement

Given a signed 32-bit integer x, return
the integer with its digits reversed.

If reversing x causes the result to go
outside the signed 32-bit integer range,
return 0.

Restriction:

Do not use a 64-bit integer to store
the reversed number.

---

## 3. Examples

Example 1:

Input: x = 123
Output: 321

Example 2:

Input: x = -123
Output: -321

Example 3:

Input: x = 120
Output: 21

Example 4:

Input: x = 1534236469
Output: 0

Explanation:

The reversed number is 9646324351.

It exceeds Integer.MAX_VALUE.

---

## 4. Constraints

-2^31 <= x <= 2^31 - 1

Integer.MIN_VALUE = -2147483648

Integer.MAX_VALUE = 2147483647

The solution must handle both positive
and negative integer overflow.

---

## 5. Concepts Covered

- Mathematical Digit Extraction
- Integer Reversal
- Modulus Operator
- Integer Division
- Negative Number Handling
- Integer Overflow
- Integer Underflow
- Two's Complement
- Boundary Conditions
- Short-Circuit Evaluation
- Logical Operators
- Early Return
- Exact Arithmetic Methods
- Time Complexity
- Space Complexity
- Constant Auxiliary Space

---

## 6. Understanding the Problem

Reversing an integer means changing
the order of its decimal digits.

Example:

123 -> 321

-123 -> -321

120 -> 21

Leading zeros are not preserved because
the return type is an integer.

The main challenge is not simply reversing
the digits.

The main challenge is preventing integer
overflow without using a larger integer type.

---

## 7. Why Do We Use Modulus?

The modulus operator extracts the
last digit of a number.

Example:

123 % 10 = 3

12 % 10 = 2

1 % 10 = 1

For negative numbers:

-123 % 10 = -3

-12 % 10 = -2

-1 % 10 = -1

In Java, a nonzero remainder has the
same sign as the dividend.

---

## 8. Why Do We Use Division?

Integer division removes the last digit.

Example:

123 / 10 = 12

12 / 10 = 1

1 / 10 = 0

For negative numbers:

-123 / 10 = -12

-12 / 10 = -1

-1 / 10 = 0

Java integer division truncates toward zero.

Therefore, both positive and negative
inputs eventually become zero.

---

## 9. How Do We Build the Reversed Number?

Formula:

reverse = reverse * 10 + digit;

Example:

Initially:

reverse = 0

First digit = 3

reverse = 0 * 10 + 3
        = 3

Second digit = 2

reverse = 3 * 10 + 2
        = 32

Third digit = 1

reverse = 32 * 10 + 1
        = 321

Multiplication by 10 shifts existing
digits one position to the left.

Adding the extracted digit places it
in the units position.

---

## 10. Why Not Simply Add the Digits?

Incorrect approach:

```java
reverse = reverse + digit;
```

Input: 123

reverse = 0 + 3 = 3

reverse = 3 + 2 = 5

reverse = 5 + 1 = 6

Output: 6

This calculates the sum of digits,
not the reversed number.

Correct approach:

```java
reverse = reverse * 10 + digit;
```

---

## 11. Initial Approach

My initial solution was:

```java
class Solution {
    public int reverse(int x) {

        int reverse = 0;

        while (x != 0) {

            int digit = x % 10;

            reverse = reverse * 10 + digit;

            x /= 10;
        }

        return reverse;
    }
}
```

This approach correctly handles ordinary
positive numbers, negative numbers and zero.

However, it does not handle integer overflow.

Example:

Input: 1534236469

Mathematical reversed value: 9646324351

Java int cannot represent this value.

The calculation overflows.

Therefore, the initial solution is incomplete.

---

## 12. Why Use x != 0 Instead of x > 0?

Incorrect condition for negative inputs:

```java
while (x > 0)
```

If x = -123, the condition is false.

The loop never executes.

Correct condition:

```java
while (x != 0)
```

This handles both positive and negative
numbers.

Integer division eventually reduces
both kinds of input to zero.

---

## 13. Why Is Math.abs() Not Required?

Java supports signed modulus and
signed integer division.

Example:

-123 % 10 = -3

-123 / 10 = -12

Therefore, negative digits can be
processed directly.

We do not need:

- Math.abs()
- A separate boolean variable
- Manual sign restoration

This also avoids the overflow problem
associated with:

Math.abs(Integer.MIN_VALUE)

---

## 14. Understanding Integer Overflow

Java int is a signed 32-bit integer.

Its range is:

-2147483648 to 2147483647

When an arithmetic result exceeds
this range, normal Java int arithmetic
wraps around.

Example:

```java
System.out.println(Integer.MAX_VALUE + 1);
```

Output:

-2147483648

Java does not automatically return zero.

Java does not automatically throw
ArithmeticException for ordinary
integer addition overflow.

---

## 15. Understanding Two's Complement

Java signed integers use two's complement.

Integer.MAX_VALUE:

01111111 11111111 11111111 11111111

Integer.MIN_VALUE:

10000000 00000000 00000000 00000000

Adding one to Integer.MAX_VALUE
produces the bit representation of
Integer.MIN_VALUE.

Therefore:

2147483647 + 1

Produces:

-2147483648

This is fixed-width integer wraparound.

---

## 16. Why Check Overflow Before Calculation?

Consider:

```java
int reverse = 214748364;
int digit = 8;

reverse = reverse * 10 + digit;
```

Mathematical result:

2147483648

Actual Java int result:

-2147483648

The original mathematical result cannot
be represented in int.

Checking the value after the calculation
using a simple maximum-value comparison
is insufficient because overflow has
already occurred.

Therefore, we check the boundary before
performing multiplication and addition.

---

## 17. Positive Overflow Condition

Maximum integer value:

2147483647

Integer.MAX_VALUE / 10 = 214748364

Integer.MAX_VALUE % 10 = 7

Two situations cause positive overflow.

### Case 1: Reverse exceeds the boundary

```java
reverse > Integer.MAX_VALUE / 10
```

Example:

reverse = 214748365

digit = 0

214748365 * 10 + 0

= 2147483650

Overflow occurs.

### Case 2: Reverse equals the boundary

```java
reverse == Integer.MAX_VALUE / 10
```

In this situation, the next digit matters.

If digit > 7, overflow occurs.

Complete condition:

```java
if (reverse > Integer.MAX_VALUE / 10 ||
    (reverse == Integer.MAX_VALUE / 10 &&
     digit > 7)) {

    return 0;
}
```

---

## 18. Positive Overflow Boundary Cases

| Reverse | Digit | Result | Status |
|---------|-------|--------|--------|
| 214748363 | 9 | 2147483639 | Safe |
| 214748364 | 6 | 2147483646 | Safe |
| 214748364 | 7 | 2147483647 | Safe |
| 214748364 | 8 | 2147483648 | Overflow |
| 214748364 | 9 | 2147483649 | Overflow |
| 214748365 | 0 | 2147483650 | Overflow |

These are illustrative intermediate
arithmetic boundary cases.

Not every intermediate combination
must be reachable from a valid int input.

---

## 19. Negative Overflow Condition

Minimum integer value:

-2147483648

Integer.MIN_VALUE / 10 = -214748364

Integer.MIN_VALUE % 10 = -8

Two situations cause negative overflow.

### Case 1: Reverse is below the boundary

```java
reverse < Integer.MIN_VALUE / 10
```

Example:

reverse = -214748365

digit = 0

-214748365 * 10 + 0

= -2147483650

The result is below Integer.MIN_VALUE.

### Case 2: Reverse equals the boundary

```java
reverse == Integer.MIN_VALUE / 10
```

If digit < -8, negative overflow occurs.

Complete condition:

```java
if (reverse < Integer.MIN_VALUE / 10 ||
    (reverse == Integer.MIN_VALUE / 10 &&
     digit < -8)) {

    return 0;
}
```

---

## 20. Negative Overflow Boundary Cases

| Reverse | Digit | Result | Status |
|---------|-------|--------|--------|
| -214748363 | -9 | -2147483639 | Safe |
| -214748364 | -7 | -2147483647 | Safe |
| -214748364 | -8 | -2147483648 | Safe |
| -214748364 | -9 | -2147483649 | Overflow |
| -214748365 | 0 | -2147483650 | Overflow |

Remember:

-9 is smaller than -8.

Negative overflow occurs when the result
goes below the minimum representable value.

---

## 21. Why Use 7 and -8?

The signed integer range is asymmetric.

Maximum:

2147483647

Minimum:

-2147483648

Therefore:

Maximum boundary digit = 7

Minimum boundary digit = -8

These values can also be obtained using:

```java
Integer.MAX_VALUE % 10
```

and:

```java
Integer.MIN_VALUE % 10
```

---

## 22. Why Use Logical OR and AND?

Positive overflow condition:

```java
reverse > Integer.MAX_VALUE / 10 ||
(reverse == Integer.MAX_VALUE / 10 &&
 digit > 7)
```

Logical OR (||):

Either overflow situation is sufficient
to return zero.

Logical AND (&&):

The next digit matters when the reversed
number is exactly at the boundary.

Java uses short-circuit evaluation.

For OR:

If the first condition is true,
the second condition is not evaluated.

For AND:

If the first condition is false,
the second condition is not evaluated.

---

## 23. Algorithm

1. Initialize reverse = 0.

2. Run a loop while x != 0.

3. Extract the last digit:

   digit = x % 10

4. Check negative overflow.

5. Return 0 if negative overflow is detected.

6. Check positive overflow.

7. Return 0 if positive overflow is detected.

8. Build the reversed number:

   reverse = reverse * 10 + digit

9. Remove the processed digit:

   x = x / 10

10. Repeat until x becomes zero.

11. Return reverse.

---

## 24. Final Java Solution - My Approach

```java
class Solution {
    public int reverse(int x) {

        int reverse = 0;

        while (x != 0) {

            int digit = x % 10;

            if (reverse < Integer.MIN_VALUE / 10 ||
                (reverse == Integer.MIN_VALUE / 10 &&
                 digit < -8)) {

                return 0;

            } else if (reverse > Integer.MAX_VALUE / 10 ||
                (reverse == Integer.MAX_VALUE / 10 &&
                 digit > 7)) {

                return 0;
            }

            reverse = reverse * 10 + digit;

            x /= 10;
        }

        return reverse;
    }
}
```

This solution uses:

- No long
- No StringBuilder
- No Math.abs()
- No additional data structure

It handles both positive and negative
numbers using signed arithmetic.

---

## 25. Code Explanation

### Step 1: Initialize Reverse

```java
int reverse = 0;
```

Stores the reversed number.

### Step 2: Loop Condition

```java
while (x != 0)
```

Processes positive and negative inputs
until all digits have been extracted.

### Step 3: Extract Last Digit

```java
int digit = x % 10;
```

Extracts the rightmost decimal digit.

### Step 4: Negative Overflow Check

```java
if (reverse < Integer.MIN_VALUE / 10 ||
    (reverse == Integer.MIN_VALUE / 10 &&
     digit < -8)) {

    return 0;
}
```

Prevents the result from going below
Integer.MIN_VALUE.

### Step 5: Positive Overflow Check

```java
else if (reverse > Integer.MAX_VALUE / 10 ||
    (reverse == Integer.MAX_VALUE / 10 &&
     digit > 7)) {

    return 0;
}
```

Prevents the result from exceeding
Integer.MAX_VALUE.

### Step 6: Build Reverse

```java
reverse = reverse * 10 + digit;
```

Adds the extracted digit to the reversed
number after verifying the boundaries.

### Step 7: Remove Processed Digit

```java
x /= 10;
```

Removes the last digit.

### Step 8: Return Result

```java
return reverse;
```

Returns the reversed integer.

---

## 26. Why Is else if Valid?

The solution uses:

```java
if (negativeOverflow) {
    return 0;
} else if (positiveOverflow) {
    return 0;
}
```

If negative overflow is detected,
the method immediately returns zero.

The positive overflow condition does
not need to be checked.

Using two independent if statements
would also be correct.

Because each overflow condition contains
an early return, both approaches are valid.

---

## 27. Dry Run - Positive Input

Input: 123

Initial reverse = 0

| Iteration | x | Digit | Previous Reverse | New Reverse |
|-----------|---|-------|------------------|-------------|
| 1 | 123 | 3 | 0 | 3 |
| 2 | 12 | 2 | 3 | 32 |
| 3 | 1 | 1 | 32 | 321 |

After the third iteration:

x = 0

Loop terminates.

Output: 321

---

## 28. Dry Run - Negative Input

Input: -123

Initial reverse = 0

| Iteration | x | Digit | Previous Reverse | New Reverse |
|-----------|---|-------|------------------|-------------|
| 1 | -123 | -3 | 0 | -3 |
| 2 | -12 | -2 | -3 | -32 |
| 3 | -1 | -1 | -32 | -321 |

After the third iteration:

x = 0

Loop terminates.

Output: -321

No separate sign handling is required.

---

## 29. Dry Run - Trailing Zero

Input: 120

Initial reverse = 0

| Iteration | x | Digit | Previous Reverse | New Reverse |
|-----------|---|-------|------------------|-------------|
| 1 | 120 | 0 | 0 | 0 |
| 2 | 12 | 2 | 0 | 2 |
| 3 | 1 | 1 | 2 | 21 |

Output: 21

Integers do not preserve leading zeros.

Therefore, the result is 21, not 021.

---

## 30. Dry Run - Positive Overflow

Input: 1534236469

| Iteration | x | Digit | New Reverse |
|-----------|---|-------|-------------|
| 1 | 1534236469 | 9 | 9 |
| 2 | 153423646 | 6 | 96 |
| 3 | 15342364 | 4 | 964 |
| 4 | 1534236 | 6 | 9646 |
| 5 | 153423 | 3 | 96463 |
| 6 | 15342 | 2 | 964632 |
| 7 | 1534 | 4 | 9646324 |
| 8 | 153 | 3 | 96463243 |
| 9 | 15 | 5 | 964632435 |
| 10 | 1 | 1 | Overflow prevented |

Before iteration 10:

reverse = 964632435

Integer.MAX_VALUE / 10 = 214748364

Condition:

964632435 > 214748364

True.

Return 0 before performing multiplication.

Mathematical reversed number:

9646324351

Final Output: 0

---

## 31. Dry Run - Negative Overflow

Input: -2147483648

| Iteration | x | Digit | New Reverse |
|-----------|---|-------|-------------|
| 1 | -2147483648 | -8 | -8 |
| 2 | -214748364 | -4 | -84 |
| 3 | -21474836 | -6 | -846 |
| 4 | -2147483 | -3 | -8463 |
| 5 | -214748 | -8 | -84638 |
| 6 | -21474 | -4 | -846384 |
| 7 | -2147 | -7 | -8463847 |
| 8 | -214 | -4 | -84638474 |
| 9 | -21 | -1 | -846384741 |
| 10 | -2 | -2 | Overflow prevented |

Before iteration 10:

reverse = -846384741

Integer.MIN_VALUE / 10 = -214748364

Condition:

-846384741 < -214748364

True.

Return 0.

Final Output: 0

---

## 32. Edge Cases

| Input | Expected Output | Reason |
|-------|-----------------|--------|
| 0 | 0 | Loop does not execute |
| 1 | 1 | Single digit |
| -1 | -1 | Negative single digit |
| 123 | 321 | Normal positive input |
| -123 | -321 | Normal negative input |
| 120 | 21 | Trailing zero |
| 1000 | 1 | Multiple trailing zeros |
| -120 | -21 | Negative trailing zero |
| 1534236469 | 0 | Positive overflow |
| -2147483648 | 0 | Negative overflow |
| 2147483647 | 0 | Positive overflow |
| 1463847412 | 2147483641 | Near maximum boundary |
| -1463847412 | -2147483641 | Near minimum boundary |

These outputs are based on logical analysis.

---

## 33. Time Complexity

Let N be the absolute mathematical
magnitude of the original nonzero input.

Each iteration divides x by 10.

Example:

1000000
    -> 100000
    -> 10000
    -> 1000
    -> 100
    -> 10
    -> 1
    -> 0

Total iterations: 7

The number of decimal digits is:

floor(log10 N) + 1

Each iteration performs:

- Modulus: O(1)
- Negative overflow check: O(1)
- Positive overflow check: O(1)
- Multiplication: O(1)
- Addition: O(1)
- Division: O(1)

Therefore:

Worst-case Time Complexity: O(log N)

More precisely:

O(1 + log N), for N >= 1.

Zero is handled in constant time.

The fixed 32-bit input range limits
the loop to at most 10 iterations.

O(log N) describes the generalized
algorithmic growth.

---

## 34. Space Complexity

The algorithm uses a fixed number
of primitive variables:

x

reverse

digit

These variables are reused during
every iteration.

No additional array, collection or
StringBuilder is required.

Therefore:

Auxiliary Space Complexity: O(1)

The returned int also occupies
constant space.

More iterations do not necessarily
mean more memory consumption.

---

## 35. Day 99 vs Day 100

| Property | Base 7 | Reverse Integer |
|----------|--------|-----------------|
| Problem | 504 | 7 |
| Modulus | % 7 | % 10 |
| Division | / 7 | / 10 |
| Return Type | String | int |
| Storage | StringBuilder | Primitive variables |
| Time | O(log N) | O(log N) |
| Auxiliary Space | O(log N) | O(1) |
| Negative Handling | Boolean + Math.abs() | Signed arithmetic |

Important learning:

The number of iterations determines
the amount of repeated work.

The amount of simultaneously stored
data determines space complexity.

---

## 36. Normal Arithmetic vs Exact Arithmetic

Normal Java integer arithmetic can
overflow without throwing an exception.

Example:

```java
int a = Integer.MAX_VALUE;

System.out.println(a + 1);
```

Output:

-2147483648

Java provides exact arithmetic methods
that detect overflow.

Examples:

```java
Math.addExact(a, b);

Math.subtractExact(a, b);

Math.multiplyExact(a, b);

Math.incrementExact(a);

Math.decrementExact(a);
```

These methods throw ArithmeticException
when the mathematical result cannot
be represented in the selected type.

---

## 37. Math.multiplyExact() Example

```java
int result = Math.multiplyExact(
    214748364,
    10
);

System.out.println(result);
```

Output:

2147483640

This result is within the int range.

However:

```java
int result = Math.multiplyExact(
    214748365,
    10
);
```

Result:

ArithmeticException

The mathematical result exceeds
Integer.MAX_VALUE.

---

## 38. Math.addExact() Example

```java
int result = Math.addExact(
    2147483640,
    8
);
```

Result:

ArithmeticException

Mathematical result:

2147483648

The result exceeds Integer.MAX_VALUE.

---

## 39. Combined Exact Arithmetic

```java
int reverse = 214748364;

int digit = 8;

int result = Math.addExact(
    Math.multiplyExact(reverse, 10),
    digit
);

System.out.println(result);
```

Step 1:

Math.multiplyExact(214748364, 10)

Result:

2147483640

Safe.

Step 2:

Math.addExact(2147483640, 8)

Mathematical result:

2147483648

Overflow occurs.

Math.addExact() throws ArithmeticException.

The print statement does not execute.

---

## 40. Important Overflow Comparison

| Expression | Result |
|------------|--------|
| Integer.MAX_VALUE + 1 | -2147483648 |
| Integer.MIN_VALUE - 1 | 2147483647 |
| Math.abs(Integer.MIN_VALUE) | -2147483648 |
| Math.absExact(Integer.MIN_VALUE) | ArithmeticException |
| Math.addExact(Integer.MAX_VALUE, 1) | ArithmeticException |
| Math.multiplyExact(214748365, 10) | ArithmeticException |
| Math.multiplyExact(214748364, 10) | 2147483640 |

Remember:

Normal arithmetic wraps around.

Exact arithmetic detects overflow.

Our algorithm prevents overflow
and returns zero as required
by the problem statement.

---

## 41. Correctness Explanation

At the beginning of each iteration,
reverse contains the digits already
extracted from the original input
in reversed order.

The modulus operation extracts the
next unprocessed digit.

The overflow conditions ensure that
the next multiplication and addition
remain within the signed int range.

Because the input is processed directly
using signed arithmetic, the extracted
digits and accumulated reverse have
compatible signs.

If an overflow condition is detected,
the algorithm returns zero.

Otherwise, multiplying reverse by 10
and adding the extracted digit builds
the correct next reversed prefix.

Integer division removes the
processed digit.

The magnitude of x decreases until
it becomes zero.

When the loop terminates normally,
all digits have been processed.

Therefore, the returned value is the
correct reversed integer.

---

## 42. Real-World Applications

### 1. Financial Applications

Overflow detection is important when
processing large transaction amounts,
balances and calculations.

Appropriate numeric types and exact
arithmetic methods help prevent
silent calculation errors.

For money, BigDecimal or carefully
managed integer minor units may be
more appropriate than int.

### 2. Backend Development

Backend services often process numeric
input received through REST APIs.

Developers must validate numeric ranges
and handle invalid calculations.

### 3. Database Applications

Java numeric types and database column
types must have compatible ranges.

Unexpected overflow can produce
incorrect application data.

### 4. Scientific Applications

Numeric boundaries are important when
performing calculations involving
large measurements.

### 5. Embedded Systems

Memory and numeric storage may be
limited in embedded environments.

Understanding fixed-width arithmetic
helps developers avoid unexpected results.

### 6. Data Validation

Boundary checking helps prevent invalid
numeric results from being accepted
by an application.

---

## 43. 5W1H Learning Technique

### WHAT?

What is Reverse Integer?

A mathematical problem that reverses
the decimal digits of an integer while
respecting numeric boundaries.

### WHY?

Why check overflow?

Because the reversed number may exceed
the signed 32-bit integer range.

### WHEN?

When should overflow checks be performed?

Before arithmetic operations that may
produce an unrepresentable result.

### WHERE?

Where is overflow handling useful?

Backend services, financial applications,
databases, embedded systems and numeric
data processing.

### WHO?

Who should understand this concept?

Java developers, backend engineers,
software engineers and interview candidates.

### HOW?

How does the algorithm work?

Extract digit -> Check boundaries
-> Multiply and add -> Remove digit
-> Repeat -> Return result.

---

## 44. Ask Yourself - Interview Questions

### Q1. What is integer reversal?

Changing the order of the decimal
digits of an integer.

### Q2. Why do we use modulus 10?

To extract the last decimal digit.

### Q3. Why do we divide by 10?

To remove the extracted digit.

### Q4. Why multiply reverse by 10?

To shift existing digits one position
to the left before adding the next digit.

### Q5. Why not simply add the digits?

Adding calculates the digit sum,
not the reversed number.

### Q6. Why use x != 0?

It handles both positive and
negative inputs.

### Q7. Why not use x > 0?

Negative inputs would skip the loop.

### Q8. What is -123 % 10 in Java?

-3.

### Q9. What is -123 / 10 in Java?

-12.

Integer division truncates toward zero.

### Q10. Why is Math.abs() unnecessary?

Signed modulus and division allow
negative numbers to be processed directly.

### Q11. What is Integer.MAX_VALUE?

2147483647.

### Q12. What is Integer.MIN_VALUE?

-2147483648.

### Q13. What is integer overflow?

An arithmetic result exceeds the
representable range of its integer type.

### Q14. Does Java automatically throw
an exception on integer overflow?

No.

Normal integer addition and multiplication
wrap around.

### Q15. Why check overflow before calculation?

The arithmetic result may already
be corrupted by wraparound if we
check it afterward.

### Q16. Why divide Integer.MAX_VALUE by 10?

To identify the safe multiplication
boundary before multiplying reverse by 10.

### Q17. Why check digit > 7?

When reverse equals the maximum boundary,
the next digit must not exceed 7.

### Q18. Why check digit < -8?

When reverse equals the minimum boundary,
the next digit must not be smaller than -8.

### Q19. Why use || in the overflow condition?

Either overflow case is sufficient
to return zero.

### Q20. Why use && in the boundary condition?

The digit comparison matters when
reverse equals the exact boundary.

### Q21. Can we use two independent if statements?

Yes.

Both conditions contain an early return.

Using else if is also correct.

### Q22. What is the time complexity?

O(log N), because the input is divided
by 10 in each iteration.

### Q23. What is the auxiliary space complexity?

O(1), because only a fixed number of
primitive variables is used.

### Q24. What is Math.addExact()?

A Java method that performs addition
and throws ArithmeticException on overflow.

### Q25. What is Math.multiplyExact()?

A Java method that performs multiplication
and throws ArithmeticException on overflow.

---

## 45. Tricky Java Output Questions

### Question 1

```java
System.out.println(-123 % 10);
```

Output:

-3

---

### Question 2

```java
System.out.println(-123 / 10);
```

Output:

-12

---

### Question 3

```java
System.out.println(Integer.MAX_VALUE + 1);
```

Output:

-2147483648

Reason:

Integer overflow.

---

### Question 4

```java
System.out.println(Integer.MIN_VALUE - 1);
```

Output:

2147483647

Reason:

Integer wraparound.

---

### Question 5

```java
int reverse = 214748364;
int digit = 8;

System.out.println(reverse * 10 + digit);
```

Output:

-2147483648

Reason:

Normal Java integer arithmetic wraps around.

---

### Question 6

```java
System.out.println(
    Math.multiplyExact(214748364, 10)
);
```

Output:

2147483640

Reason:

The result remains within int range.

---

### Question 7

```java
System.out.println(
    Math.multiplyExact(214748365, 10)
);
```

Result:

ArithmeticException

---

### Question 8

```java
System.out.println(
    Math.addExact(2147483640, 8)
);
```

Result:

ArithmeticException

---

### Question 9

```java
int reverse = 214748364;
int digit = 8;

int result = Math.addExact(
    Math.multiplyExact(reverse, 10),
    digit
);

System.out.println(result);
```

Result:

ArithmeticException

Math.multiplyExact() succeeds.

Math.addExact() throws the exception.

---

### Question 10

```java
int x = -123;
int reverse = 0;

while (x > 0) {
    reverse = reverse * 10 + x % 10;
    x /= 10;
}

System.out.println(reverse);
```

Output:

0

Reason:

The loop condition is initially false.

Correct condition:

while (x != 0)

---

## 46. Mistakes I Made During Practice

### Mistake 1: Missing Overflow Checks

My initial solution correctly reversed
ordinary positive and negative integers.

However, I forgot to include the
positive and negative overflow checks.

Improvement:

Check both boundaries before performing
multiplication and addition.

Learning:

A solution that works for normal inputs
may still fail important edge cases.

---

### Mistake 2: Incorrect Overflow Output

Question:

```java
int reverse = 214748364;
int digit = 8;

System.out.println(reverse * 10 + digit);
```

My answer:

0

Correct answer:

-2147483648

Reason:

Returning zero is a requirement of
the LeetCode problem.

It is not Java's default overflow behavior.

Learning:

Distinguish between programming language
behavior and problem-specific requirements.

---

### Mistake 3: Exact Arithmetic Methods

Question:

```java
Math.addExact(
    Math.multiplyExact(214748364, 10),
    8
);
```

My answer:

Neither method throws an exception.

Correct answer:

Math.addExact() throws ArithmeticException.

Reason:

Multiplication produces 2147483640,
which is within the int range.

Adding 8 exceeds Integer.MAX_VALUE.

Learning:

Evaluate each nested arithmetic
operation separately.

---

## 47. Practice Performance

First-attempt score: 7/10

Accuracy: 70%

Final solution: Logically correct

Strong concepts:

- Mathematical reversal
- Negative number handling
- Positive overflow conditions
- Negative overflow conditions
- Time complexity
- Space complexity

Topics requiring revision:

- Default Java overflow behavior
- Exact arithmetic methods
- Nested arithmetic evaluation

---

## 48. Key Learnings

- Modulus extracts the last digit.
- Division removes the last digit.
- Multiplication by 10 shifts digits.
- Signed arithmetic handles negative numbers.
- Math.abs() is unnecessary for this problem.
- Integer overflow must be considered.
- Boundary checks prevent invalid arithmetic.
- Maximum and minimum integer ranges differ.
- Normal Java overflow wraps around.
- Exact arithmetic detects overflow.
- Early return simplifies control flow.
- Repeated division produces logarithmic growth.
- Reusing fixed-size variables gives O(1) space.
- Edge cases are essential for correctness.

---

## 49. Quick Revision

Problem:

Reverse Integer (7)

Pattern:

Mathematics + Integer Overflow

Extract digit:

digit = x % 10;

Positive overflow:

reverse > Integer.MAX_VALUE / 10

OR

reverse == Integer.MAX_VALUE / 10
AND digit > 7

Negative overflow:

reverse < Integer.MIN_VALUE / 10

OR

reverse == Integer.MIN_VALUE / 10
AND digit < -8

Build reverse:

reverse = reverse * 10 + digit;

Remove digit:

x /= 10;

Loop condition:

x != 0

Time Complexity:

O(log N)

Auxiliary Space:

O(1)

---

## 50. Related Problems

1. Palindrome Number - LeetCode 9
2. Base 7 - LeetCode 504
3. Excel Sheet Column Title - LeetCode 168
4. Excel Sheet Column Number - LeetCode 171
5. Add Digits - LeetCode 258
6. String to Integer (atoi) - LeetCode 8
7. Reverse Bits - LeetCode 190

---

# 🏆 100 Days of Code - Challenge Completed

## 51. My Learning Journey

Over these 100 days, I explored
different data structures, algorithms,
Java concepts and problem-solving patterns.

The journey helped me improve my
logical thinking, consistency and
technical understanding.

My focus was not limited to obtaining
the correct answer.

I also practiced:

- Understanding problem statements
- Identifying appropriate approaches
- Writing Java solutions
- Performing dry runs
- Analyzing time complexity
- Analyzing space complexity
- Handling edge cases
- Learning from mistakes
- Preparing interview questions
- Documenting technical concepts

---

## 52. Topics Explored During 100 Days

| Topic | Status |
|-------|--------|
| Arrays | Practiced |
| Strings | Practiced |
| Linked Lists | Practiced |
| Stack | Practiced |
| HashMap | Practiced |
| HashSet | Practiced |
| Java Collections | Practiced |
| Binary Search | Practiced |
| Sorting | Practiced |
| Two Pointers | Practiced |
| Sliding Window | Practiced |
| Prefix Sum | Practiced |
| Matrix Problems | Practiced |
| Bit Manipulation | Practiced |
| Mathematics | Practiced |
| Complexity Analysis | Practiced |
| Java Interview Concepts | Practiced |

---

## 53. Selected Problems From My Journey

| Day | Problem | Concept |
|-----|---------|---------|
| 1 | Two Sum | Array and Hashing |
| 2 | Valid Parentheses | Stack |
| 3 | Climbing Stairs | Dynamic Programming |
| 6 | Maximum Subarray | Kadane's Algorithm |
| 7 | 3Sum | Two Pointers |
| 8 | Longest Substring Without Repeating Characters | Sliding Window |
| 9 | Container With Most Water | Two Pointers |
| 10 | Trapping Rain Water | Array |
| 15 | Product of Array Except Self | Prefix and Suffix |
| 23 | Search in Rotated Sorted Array | Binary Search |
| 28 | Koko Eating Bananas | Binary Search |
| 49 | Running Sum of 1D Array | Prefix Sum |
| 52 | Subarray Sum Equals K | Prefix Sum |
| 56 | Group Anagrams | Hashing |
| 57 | Longest Consecutive Sequence | HashSet |
| 58 | Top K Frequent Elements | Frequency Analysis |
| 69 | Reverse Linked List | Linked List |
| 76 | Min Stack | Stack |
| 78 | Linked List Cycle | Linked List |
| 84 | Spiral Matrix | Matrix Traversal |
| 88 | Rotate Image | Matrix |
| 94 | Add Two Numbers | Linked List and Carry |
| 95 | Intersection of Two Linked Lists | Reference Comparison |
| 96 | Water Bottles | Mathematics |
| 97 | Excel Sheet Column Number | Number Systems |
| 98 | Excel Sheet Column Title | Number Systems |
| 99 | Base 7 | Mathematical Conversion |
| 100 | Reverse Integer | Integer Overflow |

---

## 54. My Problem-Solving Framework

Understand the problem.

        ↓

Identify the required concepts.

        ↓

Think about the possible approaches.

        ↓

Write the Java solution.

        ↓

Perform a dry run.

        ↓

Check edge cases.

        ↓

Analyze time and space complexity.

        ↓

Understand mistakes.

        ↓

Prepare interview follow-up questions.

        ↓

Document and revise.

---

## 55. What's Next After Day 100?

The challenge is completed.

However, the learning journey continues.

Daily coding practice:

1. One DSA problem.
2. One pattern or logical problem.
3. One array problem.
4. One string problem.
5. One Java Collections problem.

Additional learning goals:

- Core Java
- Advanced Java
- Spring Boot
- Hibernate and JPA
- Spring Security
- Microservices
- REST APIs
- SQL
- Redis
- Docker
- Cloud Computing
- DevOps
- System Design
- Real-world Backend Projects

---

## 56. About Me

Name: Bharat Singh Panwar

Education:

B.Tech in Computer Science and Engineering
2026 Graduate

CGPA: 8.58

Interests:

Java Development
Backend Development
Full Stack Development
Software Engineering
Data Structures and Algorithms

Currently exploring entry-level
software development opportunities.

GitHub:

https://github.com/Bharat-Singh97

Portfolio:

https://bharat-portfolio-eta.vercel.app/

---

## 57. Final Challenge Progress

Day: 100/100

Progress: 100%

Remaining Days: 0

Status: Challenge Completed

Primary Language: Java

Final Problem: Reverse Integer

Final Solution: Mathematical Reversal
with Overflow Prevention

---

## 58. Final Takeaway

100 days of coding taught me that
learning is not about avoiding mistakes.

It is about understanding mistakes,
correcting them and continuing to improve.

Consistency builds discipline.

Practice builds confidence.

Understanding builds knowledge.

100 days completed.

A lifetime of learning ahead.

Hare Krishna!

---

Author: Bharat Singh Panwar

#Java #DSA #100DaysOfCode #ContinuousLearning
