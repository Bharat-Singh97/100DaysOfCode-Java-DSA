# 🚀 Day 99 - Base 7

## 100 Days of Code - Java DSA Challenge

Author: Bharat Singh Panwar
Day: 99/100
Date: 01 January 2027
Difficulty: Easy
Platform: LeetCode
Problem Number: 504

---

## 1. Problem Link

https://leetcode.com/problems/base-7/

---

## 2. Problem Statement

Given an integer num, return a string
representing its base-7 representation.

The input may be positive, negative or zero.

---

## 3. Examples

Example 1:

Input: num = 100
Output: "202"

Example 2:

Input: num = -7
Output: "-10"

Example 3:

Input: num = 15
Output: "21"

Example 4:

Input: num = 0
Output: "0"

---

## 4. Constraints

-10^7 <= num <= 10^7

The input is within the Java int range.

Integer.MIN_VALUE is outside the problem's
specified input constraints.

---

## 5. Concepts Covered

- Number System Conversion
- Decimal to Base-7 Conversion
- Modulus Operator
- Integer Division
- StringBuilder
- Method Overloading
- Boolean Variables
- Negative Number Handling
- Early Return
- Edge Case Handling
- Integer Overflow
- Two's Complement
- Math.abs()
- Math.absExact()
- Type Casting
- Logarithmic Time Complexity
- Logarithmic Space Complexity

---

## 6. Understand Number Systems

A number system represents numbers using
a particular base and a set of digits.

| Number System | Base | Available Digits |
|---------------|------|------------------|
| Binary | 2 | 0-1 |
| Octal | 8 | 0-7 |
| Decimal | 10 | 0-9 |
| Base-7 | 7 | 0-6 |
| Hexadecimal | 16 | 0-9, A-F |

Base-7 contains seven possible digits:

0, 1, 2, 3, 4, 5, 6

After 6, the next number is represented
as 10 in Base-7.

---

## 7. Decimal vs Base-7

| Decimal | Base-7 |
|---------|--------|
| 0 | 0 |
| 1 | 1 |
| 2 | 2 |
| 3 | 3 |
| 4 | 4 |
| 5 | 5 |
| 6 | 6 |
| 7 | 10 |
| 8 | 11 |
| 9 | 12 |
| 14 | 20 |
| 15 | 21 |
| 48 | 66 |
| 49 | 100 |
| 100 | 202 |

---

## 8. Mathematical Representation

Consider Base-7 number 202.

202 in Base-7:

= 2 * 7^2 + 0 * 7^1 + 2 * 7^0

= 98 + 0 + 2

= 100 in decimal.

Similarly:

21 in Base-7:

= 2 * 7^1 + 1 * 7^0

= 14 + 1

= 15 in decimal.

---

## 9. Connection with Day 97 and Day 98

Day 97:
Excel Sheet Column Number (171)

Convert an Excel title into a decimal number.

ABC -> 731

Day 98:
Excel Sheet Column Title (168)

Convert a decimal number into an Excel title.

731 -> ABC

Day 99:
Base 7 (504)

Convert a decimal number into Base-7.

100 -> 202

All three problems involve positional
number systems and mathematical conversion.

---

## 10. Standard vs Bijective Number Systems

| Property | Excel Column Title | Base-7 |
|----------|--------------------|--------|
| Number System | Bijective Base-26 | Standard Base-7 |
| Digits | 1-26 | 0-6 |
| Zero Digit | Not available | Available |
| Decrement Required | Yes | No |
| Modulus | % 26 | % 7 |
| Division | / 26 | / 7 |
| Reverse After Append | Yes | Yes |

Excel numbering requires decrementing because
its digits start from 1.

Base-7 already contains zero.

Therefore, no decrement is required.

---

## 11. Why Do We Use Modulus?

The modulus operator extracts the remainder
after division.

Example:

15 % 7 = 1

The remainder represents the rightmost
Base-7 digit.

Since the base is 7, every remainder of
a nonnegative integer is between 0 and 6.

---

## 12. Why Do We Use Division?

Integer division removes the digit that
has already been extracted.

Example:

15 / 7 = 2

The remaining number is 2.

We continue processing until the number
becomes zero.

Mathematically:

N = 7 * quotient + remainder

Therefore:

remainder = N % 7

quotient = N / 7

---

## 13. Why Do We Reverse the Result?

Modulus extracts digits from right to left.

Example:

Input: 15

First extracted digit: 1
Second extracted digit: 2

StringBuilder: "12"

Expected output: "21"

Therefore, we reverse the collected digits.

---

## 14. Handling Zero

Consider:

```java
int num = 0;

while (num > 0) {
    // Extract digits
}
```

The condition is false.

The loop does not execute.

Without special handling, the result
would be an empty string.

But the correct Base-7 representation
of zero is "0".

Solution:

```java
if (num == 0) {
    return "0";
}
```

This is an example of early return.

---

## 15. Handling Negative Numbers

Consider:

num = -15

Expected output:

"-21"

If we directly use:

```java
while (num > 0)
```

The condition is false for negative inputs.

Therefore, the loop does not execute.

We need to convert the number into its
absolute value before processing.

However, converting the number into its
absolute value removes its original sign.

Therefore, we preserve the sign first.

```java
boolean isNegative = num < 0;

num = Math.abs(num);
```

Example:

Original number: -15

isNegative = true

Updated number: 15

After extracting the digits, we restore
the negative sign.

---

## 16. Why Append the Negative Sign Before Reverse?

Suppose:

StringBuilder = "12"

isNegative = true

Approach 1:

Append the negative sign first.

"12" -> "12-"

Reverse:

"12-" -> "-21"

Correct.

Approach 2:

Reverse first.

"12" -> "21"

Append negative sign:

"21" -> "21-"

Incorrect.

Therefore, when using append(), the negative
sign must be added before the reverse operation.

Alternatively:

```java
sb.reverse();

if (isNegative) {
    sb.insert(0, '-');
}
```

This also produces the correct result.

---

## 17. Algorithm

1. Check whether num is zero.
2. Return "0" if the input is zero.
3. Store whether the original number is negative.
4. Convert num into its absolute value.
5. Create an empty StringBuilder.
6. Run a loop while num is greater than zero.
7. Extract the remainder using num % 7.
8. Append the remainder to StringBuilder.
9. Divide num by 7.
10. Repeat until num becomes zero.
11. Append '-' if the original number was negative.
12. Reverse the StringBuilder.
13. Convert it into a String and return.

---

## 18. Java Solution - My Approach

```java
class Solution {
    public String convertToBase7(int num) {

        if (num == 0) {
            return "0";
        }

        boolean isNegative = num < 0;

        num = Math.abs(num);

        StringBuilder sb = new StringBuilder();

        while (num > 0) {
            sb.append(num % 7);
            num /= 7;
        }

        if (isNegative) {
            sb.append('-');
        }

        return sb.reverse().toString();
    }
}
```

---

## 19. Code Explanation

### Step 1: Handle Zero

```java
if (num == 0) {
    return "0";
}
```

Handles the zero edge case before executing
the main conversion logic.

### Step 2: Preserve Original Sign

```java
boolean isNegative = num < 0;
```

Stores true if the original number is negative.

Otherwise, stores false.

### Step 3: Calculate Absolute Value

```java
num = Math.abs(num);
```

Converts a negative input into its positive
magnitude within the problem's constraints.

### Step 4: Create StringBuilder

```java
StringBuilder sb = new StringBuilder();
```

Creates a mutable object for storing
the extracted digits.

### Step 5: Extract Digits

```java
while (num > 0) {
    sb.append(num % 7);
    num /= 7;
}
```

Modulus extracts the rightmost digit.

Division removes the extracted digit.

### Step 6: Restore Sign

```java
if (isNegative) {
    sb.append('-');
}
```

Appends the negative sign only when
the original input was negative.

### Step 7: Return Result

```java
return sb.reverse().toString();
```

Reverses the digits and places the negative
sign at the beginning if present.

Converts StringBuilder into the required String.

---

## 20. Dry Run - Input 100

Expected Output: "202"

isNegative = false

num = Math.abs(100) = 100

| Iteration | Number | Remainder | StringBuilder | Next Number |
|-----------|--------|-----------|---------------|-------------|
| 1 | 100 | 2 | 2 | 14 |
| 2 | 14 | 0 | 20 | 2 |
| 3 | 2 | 2 | 202 | 0 |

Loop terminates.

isNegative = false

No negative sign is appended.

Reverse "202" -> "202"

Final Output: "202"

---

## 21. Dry Run - Input -15

Expected Output: "-21"

Original num = -15

isNegative = true

num = Math.abs(-15) = 15

| Iteration | Number | Remainder | StringBuilder | Next Number |
|-----------|--------|-----------|---------------|-------------|
| 1 | 15 | 1 | 1 | 2 |
| 2 | 2 | 2 | 12 | 0 |

Loop terminates.

isNegative = true

Append '-'

StringBuilder = "12-"

Reverse "12-" -> "-21"

Final Output: "-21"

---

## 22. Dry Run - Input 49

Expected Output: "100"

| Iteration | Number | Remainder | StringBuilder | Next Number |
|-----------|--------|-----------|---------------|-------------|
| 1 | 49 | 0 | 0 | 7 |
| 2 | 7 | 0 | 00 | 1 |
| 3 | 1 | 1 | 001 | 0 |

Reverse "001" -> "100"

Final Output: "100"

---

## 23. Why Not Use num >= 0?

Incorrect loop:

```java
while (num >= 0) {
    sb.append(num % 7);
    num /= 7;
}
```

Consider num = 7.

| Iteration | Number | Remainder | Next Number |
|-----------|--------|-----------|-------------|
| 1 | 7 | 0 | 1 |
| 2 | 1 | 1 | 0 |
| 3 | 0 | 0 | 0 |
| 4 | 0 | 0 | 0 |

Once num becomes zero:

0 >= 0 is always true.

0 / 7 is always zero.

The loop never terminates normally.

StringBuilder keeps growing and may
eventually cause OutOfMemoryError.

Correct condition:

```java
while (num > 0)
```

Learning:

Always ensure that the loop condition
eventually becomes false.

---

## 24. StringBuilder and Method Overloading

In Day 98, we used:

```java
char ch = (char) ('A' + remainder);

sb.append(ch);
```

In Day 99, we directly use:

```java
sb.append(num % 7);
```

Why does this work?

StringBuilder provides overloaded append()
methods.

Examples:

append(int)
append(char)
append(String)
append(boolean)
append(long)
append(double)

When we pass an integer, append(int)
appends its textual representation.

Example:

```java
StringBuilder sb = new StringBuilder();

sb.append(2);
sb.append(0);
sb.append(2);

System.out.println(sb);
```

Output:

202

This is a practical example of method
overloading and compile-time polymorphism.

---

## 25. append(int) vs append(char)

Example:

```java
StringBuilder sb = new StringBuilder();

sb.append(65);

System.out.println(sb);
```

Output:

65

Now consider:

```java
StringBuilder sb = new StringBuilder();

sb.append((char) 65);

System.out.println(sb);
```

Output:

A

Reason:

append(int) appends the textual representation
of the integer.

append(char) appends the corresponding character.

For Base-7, the remainder is between 0 and 6.

Therefore, append(int) directly appends the
correct single digit.

---

## 26. Time Complexity Analysis

Let N be the absolute value of the original
nonzero input.

During every iteration:

num = num / 7

Example:

1,000,000
    -> 142857
    -> 20408
    -> 2915
    -> 416
    -> 59
    -> 8
    -> 1
    -> 0

Only eight iterations.

Let k be the number of generated digits.

For positive N:

k = floor(log7 N) + 1

Loop: O(k)

All append operations: O(k)

Appending sign: O(1) amortized

Reverse: O(k)

Conversion to String: O(k)

Total:

O(k) + O(k) + O(k)

= O(k)

Therefore:

Time Complexity: O(log N)

More precisely, O(1 + log N) for N >= 1.

Zero is handled in O(1) time.

For the fixed Java int input range, the
number of digits is bounded.

Logarithmic complexity describes the
generalized growth of the algorithm.

---

## 27. Space Complexity Analysis

Primitive variables:

num        -> O(1)
isNegative -> O(1)

StringBuilder stores k digits and possibly
one negative sign.

Since k grows logarithmically with N:

StringBuilder storage: O(log N)

Returned String: O(log N)

Auxiliary Space: O(log N)

Output Space: O(log N)

Zero requires constant space.

Important:

Creating only one object does not mean
the space complexity is O(1).

The amount of data stored inside the
object must be considered.

---

## 28. Understand Logarithmic Space Practically

| Input N | Base-7 Output | Stored Digits |
|---------|---------------|---------------|
| 7 | 10 | 2 |
| 49 | 100 | 3 |
| 343 | 1000 | 4 |
| 2401 | 10000 | 5 |
| 16807 | 100000 | 6 |

Every sevenfold increase in these inputs
requires only one additional digit.

Therefore, storage grows logarithmically,
not linearly.

Additional example:

```java
int n = 1024;

ArrayList<Integer> list = new ArrayList<>();

while (n > 0) {
    list.add(n);
    n /= 2;
}
```

Stored elements:

1024, 512, 256, 128, 64, 32,
16, 8, 4, 2, 1

Total elements: 11

Auxiliary Space: O(log N)

The data structure name does not determine
its complexity.

The number of stored elements determines
its storage growth.

---

## 29. Important Java Interview Concept

### Can Math.abs() return a negative number?

Yes.

Consider:

```java
int num = Integer.MIN_VALUE;

System.out.println(Math.abs(num));
```

Output:

-2147483648

This happens because Java int is a
32-bit signed integer.

Integer.MIN_VALUE = -2147483648

Integer.MAX_VALUE = 2147483647

The positive magnitude of Integer.MIN_VALUE
is 2147483648.

This value cannot be represented using int.

Therefore, negating Integer.MIN_VALUE
causes integer overflow.

The resulting int value remains negative.

Normal integer overflow does not automatically
throw ArithmeticException.

---

## 30. Understanding Two's Complement

Java signed integers use two's complement.

Integer.MAX_VALUE:

01111111 11111111 11111111 11111111

Integer.MIN_VALUE:

10000000 00000000 00000000 00000000

The signed int range is:

-2^31 to 2^31 - 1

There is one more negative value than
positive values.

Therefore, the positive magnitude of
Integer.MIN_VALUE cannot fit inside int.

---

## 31. How to Prevent Math.abs() Overflow?

Incorrect approach:

```java
long result = (long) Math.abs(num);
```

Why incorrect?

Math.abs(num) executes first using int.

Overflow has already occurred before
the conversion into long.

Correct approach:

```java
long result = Math.abs((long) num);
```

Convert the input into long before
calculating its absolute value.

Example:

```java
int num = Integer.MIN_VALUE;

System.out.println(Math.abs(num));

System.out.println(Math.abs((long) num));

System.out.println((long) Math.abs(num));
```

Output:

-2147483648
2147483648
-2147483648

Learning:

The order of type casting matters.

---

## 32. Math.abs() vs Math.absExact()

Math.abs():

Returns the absolute value when representable.

For Integer.MIN_VALUE, the result remains
negative due to overflow.

Math.absExact():

Throws ArithmeticException when the absolute
value cannot be represented.

Example:

```java
System.out.println(
    Math.absExact(Integer.MIN_VALUE)
);
```

Result:

ArithmeticException

Math.absExact() is available from Java 15.

Comparison:

| Expression | Result |
|------------|--------|
| Math.abs(Integer.MIN_VALUE) | -2147483648 |
| Math.abs((long) Integer.MIN_VALUE) | 2147483648 |
| (long) Math.abs(Integer.MIN_VALUE) | -2147483648 |
| Math.absExact(Integer.MIN_VALUE) | ArithmeticException |
| Integer.MAX_VALUE + 1 | -2147483648 |
| Math.addExact(Integer.MAX_VALUE, 1) | ArithmeticException |

---

## 33. Additional Approach - Handle Entire int Range

The original solution is correct within
the given LeetCode constraints.

For general-purpose applications that
accept every possible int value, we can
use long to avoid Math.abs(int) overflow.

```java
class Solution {
    public String convertToBase7(int num) {

        if (num == 0) {
            return "0";
        }

        boolean isNegative = num < 0;

        long value = Math.abs((long) num);

        StringBuilder sb = new StringBuilder();

        while (value > 0) {
            sb.append(value % 7);
            value /= 7;
        }

        if (isNegative) {
            sb.append('-');
        }

        return sb.reverse().toString();
    }
}
```

This is an additional robustness improvement,
not required for the original problem constraints.

Time Complexity: O(log N)

Auxiliary Space: O(log N)

---

## 34. Can We Use Java's Built-in Method?

Yes.

Java provides Integer.toString(int, int).

```java
class Solution {
    public String convertToBase7(int num) {
        return Integer.toString(num, 7);
    }
}
```

This converts the integer into its
representation using radix 7.

It also handles zero and negative numbers.

However, implementing the conversion manually
helps us understand the internal mathematical
logic and edge cases.

---

## 35. Edge Cases

| Input | Expected Output | Explanation |
|-------|-----------------|-------------|
| 0 | 0 | Zero edge case |
| 1 | 1 | Single digit |
| 6 | 6 | Largest single Base-7 digit |
| 7 | 10 | First two-digit value |
| 15 | 21 | Multiple digits |
| 48 | 66 | Boundary value |
| 49 | 100 | Power of seven |
| 100 | 202 | Internal zero |
| -1 | -1 | Negative single digit |
| -7 | -10 | Negative boundary |
| -15 | -21 | Negative multiple digits |
| -100 | -202 | Negative with internal zero |

Integer.MIN_VALUE requires the additional
long-based approach if the input range
is extended beyond the problem constraints.

---

## 36. Correctness Explanation

For a nonnegative integer N:

N = 7 * quotient + remainder

Where remainder is between 0 and 6.

Every iteration extracts the correct
rightmost Base-7 digit.

Integer division produces the remaining
prefix.

The number decreases until it becomes zero.

The digits are collected in reverse order.

Reversing restores their correct order.

If the original number was negative,
the negative sign is restored.

Zero is handled separately.

Therefore, the algorithm returns the correct
Base-7 representation for every valid input.

---

## 37. Real-World Applications

### 1. Computer Number Systems

The same mathematical approach is used
for conversions between decimal, binary,
octal and hexadecimal.

### 2. Digital Electronics

Binary conversion helps in understanding
digital circuits and bit representations.

### 3. Networking

Hexadecimal and binary representations
are commonly used in network addressing
and protocol analysis.

### 4. Backend Development

Understanding integer overflow helps
developers handle numeric boundaries
and prevent unexpected calculation errors.

### 5. Custom Identifiers

Base conversion can be used when designing
compact identifiers using a particular
set of available symbols.

### 6. Financial Applications

Numeric overflow is an important concern
when processing large transaction values.

Appropriate numeric types and overflow
checks must be selected according to
application requirements.

For monetary calculations, exact decimal
representation may require BigDecimal
or carefully managed integer minor units.

---

## 38. 5W1H Learning Technique

### WHAT?

What is Base-7 conversion?

Representing a decimal integer using
digits from 0 to 6.

### WHY?

Why use modulus and division?

Modulus extracts the rightmost digit.

Division removes the extracted digit.

### WHEN?

When should we use this approach?

When implementing manual number system
conversion or learning positional notation.

### WHERE?

Where can this concept be applied?

Computer systems, networking, digital
electronics and identifier generation.

### WHO?

Who benefits from understanding this?

Software developers, computer science
students and interview candidates.

### HOW?

How does the algorithm work?

Handle zero -> Preserve sign -> Absolute value
-> Modulus -> Append -> Division
-> Restore sign -> Reverse.

---

## 39. Ask Yourself - Interview Questions

### Q1. What is a number system?

A method of representing numbers using
a defined set of symbols and a base.

### Q2. What is Base-7?

A positional number system that uses
seven digits, from 0 to 6.

### Q3. Why is 7 not a valid Base-7 digit?

The valid digits of a standard base-b
number system range from 0 to b - 1.

### Q4. Why do we use modulus 7?

To extract the rightmost Base-7 digit.

### Q5. Why do we divide by 7?

To remove the extracted digit and process
the remaining number.

### Q6. Why is decrement unnecessary?

Base-7 includes zero as a valid digit.

Unlike Excel numbering, it is not
a bijective number system.

### Q7. Why do we reverse the result?

Digits are extracted from right to left.

Appending stores them in reverse order.

### Q8. Why handle zero separately?

The loop condition num > 0 is false
when num is zero.

Without special handling, the result
would be an empty string.

### Q9. Why not use num >= 0?

When num becomes zero, it remains zero
after division.

The loop condition stays true forever.

### Q10. Why preserve the negative sign?

Math.abs() removes the original sign
for representable absolute values.

We need to remember whether the original
number was negative.

### Q11. Why use a boolean variable?

Only two states are required:

Negative or nonnegative.

A boolean represents these states clearly.

### Q12. Why append the negative sign before reverse?

After reversing, the appended negative
sign moves to the beginning.

### Q13. Can we append the sign after reverse?

Yes, using insert(0, '-').

Appending normally after reverse would
place the sign at the end.

### Q14. Why use StringBuilder?

StringBuilder is mutable and allows
efficient repeated appending.

### Q15. Why can we append an integer directly?

StringBuilder provides append(int),
which appends the integer's textual
representation.

### Q16. What is method overloading?

Defining multiple methods with the same
name but different parameter lists.

StringBuilder.append() is a practical example.

### Q17. What is the time complexity?

O(log N), because the number is divided
by seven during each iteration.

### Q18. What is the auxiliary space complexity?

O(log N), because StringBuilder stores
a logarithmic number of digits.

### Q19. Why is space not O(N)?

We do not store N elements.

We store only one digit per iteration.

The number of iterations grows logarithmically.

### Q20. Why is space not O(1)?

The amount of data inside StringBuilder
increases with the input magnitude.

### Q21. What is integer overflow?

An arithmetic result exceeds the
representable range of its integer type.

### Q22. Can Math.abs() return a negative value?

Yes.

Math.abs(Integer.MIN_VALUE) returns
Integer.MIN_VALUE due to overflow.

### Q23. Does integer overflow always throw an exception?

No.

Normal Java integer arithmetic wraps
within its fixed-width representation.

Exact arithmetic methods can detect
overflow and throw ArithmeticException.

### Q24. Why cast to long before Math.abs()?

Casting first allows the absolute value
to be calculated using the larger long range.

Casting afterward cannot undo overflow
that has already occurred.

### Q25. Can we use a built-in Java method?

Yes.

Integer.toString(num, 7)

However, manual implementation is useful
for understanding the conversion logic.

---

## 40. Tricky Java Output Questions

### Question 1

```java
System.out.println(15 % 7);
System.out.println(15 / 7);
```

Output:

1
2

---

### Question 2

```java
System.out.println(-15 % 7);
System.out.println(-15 / 7);
```

Output:

-1
-2

Reason:

Java integer division truncates toward zero.

The remainder follows the sign of the dividend
when the remainder is nonzero.

---

### Question 3

```java
StringBuilder sb = new StringBuilder();

sb.append(65);

System.out.println(sb);
```

Output:

65

Reason:

append(int) appends the integer's
textual representation.

---

### Question 4

```java
StringBuilder sb = new StringBuilder();

sb.append((char) 65);

System.out.println(sb);
```

Output:

A

Reason:

append(char) appends a character.

---

### Question 5

```java
StringBuilder sb = new StringBuilder("12");

sb.append('-');

System.out.println(sb.reverse());
```

Output:

-21

---

### Question 6

```java
int num = Integer.MIN_VALUE;

System.out.println(Math.abs(num));
```

Output:

-2147483648

Reason:

Integer overflow.

---

### Question 7

```java
int num = Integer.MIN_VALUE;

System.out.println(Math.abs((long) num));
```

Output:

2147483648

Reason:

Conversion to long occurs before
calculating the absolute value.

---

### Question 8

```java
int num = Integer.MIN_VALUE;

System.out.println((long) Math.abs(num));
```

Output:

-2147483648

Reason:

Integer overflow occurs before casting.

---

### Question 9

```java
System.out.println(Integer.MAX_VALUE + 1);
```

Output:

-2147483648

Reason:

Integer overflow wraps around.

---

### Question 10

```java
System.out.println(
    Math.addExact(Integer.MAX_VALUE, 1)
);
```

Result:

ArithmeticException

Reason:

addExact() explicitly checks for overflow.

---

## 41. Mistakes I Made During Practice

### Mistake 1: Incorrect Digit Order

Question:

Convert decimal 15 into Base-7.

My answer:

12

Correct answer:

21

Reason:

The extracted digits must be reversed.

Learning:

Always distinguish between extraction order
and final representation.

---

### Mistake 2: Incorrect Space Complexity

My answer:

O(N)

Correct answer:

O(log N)

Reason:

StringBuilder stores one digit per
division by seven.

The number of stored digits grows
logarithmically.

Learning:

Analyze the amount of stored data,
not just the data structure being used.

I also practiced an ArrayList example
with repeated division by two and
correctly identified O(log N) space.

---

### Mistake 3: Incorrect Integer Overflow Output

Question:

Math.abs(Integer.MIN_VALUE)

My answer:

ArithmeticException

Correct answer:

-2147483648

Reason:

Normal Java integer overflow does not
automatically throw an exception.

Math.absExact() can throw ArithmeticException
for this case.

Learning:

Understand the difference between normal
arithmetic and overflow-checking methods.

---

### Initial Code Improvement

My initial code converted negative numbers
using Math.abs() without preserving the sign.

Improved approach:

boolean isNegative = num < 0;

num = Math.abs(num);

Learning:

Preserve required information before
modifying the original input.

---

## 42. Key Learnings

- Base-7 contains digits from 0 to 6.
- Modulus extracts the rightmost digit.
- Division removes the extracted digit.
- Standard number systems do not require
  Excel-style decrement.
- Extracted digits must be reversed.
- Preserve the original sign before Math.abs().
- Handle zero using early return.
- Ensure loop termination.
- StringBuilder supports method overloading.
- append(int) and append(char) behave differently.
- Repeated division produces logarithmic growth.
- One object does not necessarily mean O(1) space.
- Integer overflow does not always throw exceptions.
- Math.abs(Integer.MIN_VALUE) remains negative.
- Casting before arithmetic can prevent overflow.
- Math.absExact() detects absolute-value overflow.

---

## 43. Quick Revision

Problem:
Base 7 (504)

Pattern:
Mathematical Number System Conversion

Main Logic:

if (num == 0) {
    return "0";
}

boolean isNegative = num < 0;

num = Math.abs(num);

while (num > 0) {
    sb.append(num % 7);
    num /= 7;
}

if (isNegative) {
    sb.append('-');
}

return sb.reverse().toString();

Time Complexity:
O(log N)

Auxiliary Space:
O(log N)

Important Interview Concept:

Math.abs(Integer.MIN_VALUE)
returns -2147483648.

To prevent overflow:

Math.abs((long) num)

---

## 44. Related Problems

1. Excel Sheet Column Number - LeetCode 171
2. Excel Sheet Column Title - LeetCode 168
3. Convert a Number to Hexadecimal - LeetCode 405
4. Add Binary - LeetCode 67
5. Reverse Integer - LeetCode 7
6. Palindrome Number - LeetCode 9

---

## 45. Challenge Progress

Day: 99/100

Progress: 99%

Remaining Days: 1

Status: Learning Completed

Solution: Independently Completed

Approach: Mathematical Conversion + StringBuilder

---

## 46. Final Takeaway

Solving a problem is important.

Understanding why the solution works
is even more valuable.

Today's problem strengthened my knowledge
of number systems, Java StringBuilder,
logarithmic complexity and integer overflow.

One more day to complete the challenge.

But learning does not end on Day 100.

---

Author: Bharat Singh Panwar

#Java #DSA #100DaysOfCode
