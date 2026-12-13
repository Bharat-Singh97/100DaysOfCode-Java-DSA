# Day 80 – Subtract the Product and Sum of Digits of an Integer

## Problem Information

- LeetCode Problem: 1281
- Difficulty: Easy
- Language: Java
- Topics: Mathematics, Loops, Digit Extraction, Recursion

## Problem Link

https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/

---

## Problem Statement

Given an integer n, return the difference between
the product of its digits and the sum of its digits.

Formula:

Result = Product of Digits - Sum of Digits

---

## Examples

### Example 1

Input: n = 234

Product = 2 × 3 × 4 = 24
Sum = 2 + 3 + 4 = 9

Output: 24 - 9 = 15

### Example 2

Input: n = 4421

Product = 4 × 4 × 2 × 1 = 32
Sum = 4 + 4 + 2 + 1 = 11

Output: 32 - 11 = 21

### Example 3

Input: n = 105

Product = 1 × 0 × 5 = 0
Sum = 1 + 0 + 5 = 6

Output: 0 - 6 = -6

---

## Constraints

- 1 <= n <= 10^5
- Digits may contain zero.
- The result may be positive, negative or zero.

---

## Basic Mathematical Concepts

### 1. Additive Identity

Zero is the additive identity.

a + 0 = a

Therefore:

```java
int sum = 0;
```

### 2. Multiplicative Identity

One is the multiplicative identity.

a × 1 = a

Therefore:

```java
int product = 1;
```

If product is initialized with zero, every
multiplication will produce zero.

### 3. Extracting the Last Digit

```java
int lastDigit = n % 10;
```

Example:

234 % 10 = 4

### 4. Removing the Last Digit

```java
n /= 10;
```

Example:

234 / 10 = 23

Java integer division discards the fractional part.

---

## Approach 1: Brute Force – String Conversion

### Intuition

Convert the integer into a String so that
every digit can be accessed individually.

### Algorithm

1. Convert n into a String.
2. Initialize product = 1.
3. Initialize sum = 0.
4. Traverse every character.
5. Convert the character into an integer digit.
6. Update product and sum.
7. Return product - sum.

### Java Code

```java
class Solution {
    public int subtractProductAndSum(int n) {

        String str = String.valueOf(n);

        int product = 1;
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {

            int digit = str.charAt(i) - '0';

            product *= digit;
            sum += digit;
        }

        return product - sum;
    }
}
```

### Why subtract '0'?

Numeric characters have corresponding character codes.

'4' - '0' = 52 - 48 = 4

This converts the character into its integer value.

### Dry Run

Input: n = 234

str = "234"
product = 1
sum = 0

| Iteration | Character | Digit | Product | Sum |
|-----------|-----------|-------|---------|-----|
| 1 | '2' | 2 | 2 | 2 |
| 2 | '3' | 3 | 6 | 5 |
| 3 | '4' | 4 | 24 | 9 |

Result = 24 - 9 = 15

### Complexity Analysis

Let d be the number of digits.

- Time Complexity: O(d) = O(log n)
- Auxiliary Space Complexity: O(d) = O(log n)

The String requires additional memory.

---

## Approach 2: Optimized Mathematical Approach

### Intuition

Instead of converting the integer into a String,
extract each digit mathematically using the
modulo and division operators.

This avoids unnecessary additional memory.

### Algorithm

1. Initialize product = 1.
2. Initialize sum = 0.
3. Run a while loop until n becomes zero.
4. Extract the last digit using n % 10.
5. Multiply product by the extracted digit.
6. Add the extracted digit to sum.
7. Remove the last digit using n /= 10.
8. Return product - sum.

### Java Code – My Solution

```java
class Solution {
    public int subtractProductAndSum(int n) {

        int product = 1;
        int sum  = 0;

        while(n > 0){
            int lastDigit = n % 10;
            product *= lastDigit;
            sum += lastDigit;
            n /=10;
        }

        return product - sum;

    }
}
```

---

## Detailed Dry Run

Input: n = 234

Initially:

n = 234
product = 1
sum = 0

### Iteration 1

lastDigit = 234 % 10 = 4

product = 1 × 4 = 4

sum = 0 + 4 = 4

n = 234 / 10 = 23

### Iteration 2

lastDigit = 23 % 10 = 3

product = 4 × 3 = 12

sum = 4 + 3 = 7

n = 23 / 10 = 2

### Iteration 3

lastDigit = 2 % 10 = 2

product = 12 × 2 = 24

sum = 7 + 2 = 9

n = 2 / 10 = 0

### Loop Terminates

n = 0

Return product - sum

= 24 - 9

= 15

### Dry Run Table

| Iteration | n | Last Digit | Product | Sum |
|-----------|---|------------|---------|-----|
| Initial | 234 | - | 1 | 0 |
| 1 | 234 | 4 | 4 | 4 |
| 2 | 23 | 3 | 12 | 7 |
| 3 | 2 | 2 | 24 | 9 |
| End | 0 | - | 24 | 9 |

Final Output: 15

---

## Edge Case Dry Run – Number Contains Zero

Input: n = 105

Initially:

product = 1
sum = 0

| Iteration | n | Digit | Product | Sum |
|-----------|---|-------|---------|-----|
| 1 | 105 | 5 | 5 | 5 |
| 2 | 10 | 0 | 0 | 5 |
| 3 | 1 | 1 | 0 | 6 |

Result = 0 - 6 = -6

### Important Observation

Once product becomes zero, it remains zero
for all subsequent multiplications.

However, we must continue the loop because
the remaining digits contribute to the sum.

---

## Complexity Analysis

### Time Complexity: O(log n)

The number is divided by 10 in each iteration.

Example:

12345 -> 1234 -> 123 -> 12 -> 1 -> 0

The number of iterations equals the number
of digits.

Number of digits:

d = floor(log10(n)) + 1

Therefore, time complexity is O(d).

### Auxiliary Space Complexity: O(1)

Only a fixed number of integer variables are used.

No String, Array or additional collection is required.

---

## Approach 3: Recursive Approach

### Intuition

Instead of using a while loop, process one
digit during each recursive function call.

Pass the updated product and sum to the
next recursive call.

### Algorithm

1. Call calculate(n, 1, 0).
2. If n == 0, return product - sum.
3. Extract the last digit.
4. Update product and sum.
5. Recursively process n / 10.
6. Return the final result.

### Java Code

```java
class Solution {
    public int subtractProductAndSum(int n) {

        return calculate(n, 1, 0);
    }

    private int calculate(int n, int product, int sum) {

        if (n == 0) {
            return product - sum;
        }

        int digit = n % 10;

        return calculate(
            n / 10,
            product * digit,
            sum + digit
        );
    }
}
```

### Recursive Dry Run

Input: n = 234

```text
calculate(234, 1, 0)

    digit = 4

    calculate(23, 4, 4)

        digit = 3

        calculate(2, 12, 7)

            digit = 2

            calculate(0, 24, 9)

                Base condition reached

                return 24 - 9

                return 15

            return 15

        return 15

    return 15
```

Final Output: 15

### Complexity Analysis

- Time Complexity: O(log n)
- Auxiliary Space Complexity: O(log n)

Each recursive call consumes stack memory.

Java does not guarantee tail-call optimization,
even when the recursive call is the last operation.

---

## Comparison of All Approaches

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| String Conversion | O(log n) | O(log n) |
| Mathematical Approach | O(log n) | O(1) |
| Recursion | O(log n) | O(log n) |

### Recommended Approach

The iterative mathematical approach is preferred
because it achieves optimal time complexity
with constant auxiliary space.

---

## Difference Between Day 79 and Day 80

### Day 79: Count the Digits That Divide a Number

LeetCode 2520

We preserved the original number because every
digit needed to be compared with that number.

```java
int original = num;

if (original % lastDigit == 0) {
    count++;
}
```

### Day 80: Subtract Product and Sum of Digits

LeetCode 1281

We only need individual digits to calculate
their product and sum.

```java
product *= lastDigit;
sum += lastDigit;
```

Therefore, preserving the original number
is not necessary.

### Key Difference

| Feature | Day 79 | Day 80 |
|---------|--------|--------|
| Original number required | Yes | No |
| Zero digit allowed | No | Yes |
| Main operation | Divisibility | Multiplication and Addition |
| Optimized time | O(log n) | O(log n) |
| Optimized space | O(1) | O(1) |

---

## Common Mistakes

### Mistake 1: Initializing Product with Zero

Incorrect:

```java
int product = 0;
```

Correct:

```java
int product = 1;
```

### Mistake 2: Initializing Sum with One

Incorrect:

```java
int sum = 1;
```

Correct:

```java
int sum = 0;
```

### Mistake 3: Forgetting to Remove the Last Digit

```java
n /= 10;
```

Without this statement, the loop may run forever.

### Mistake 4: Reversing the Return Expression

Incorrect:

```java
return sum - product;
```

Correct:

```java
return product - sum;
```

### Mistake 5: Stopping When a Zero Digit Appears

Even if product becomes zero, the remaining
digits must still be processed to calculate sum.

### Mistake 6: Assuming the Result Is Always Positive

Example:

n = 111

Product = 1
Sum = 3

Result = -2

### Mistake 7: Ignoring the Recursive Base Condition

Without a proper base condition, recursion
can cause StackOverflowError.

---

## Edge Cases

| Input | Product | Sum | Expected Output |
|-------|---------|-----|-----------------|
| 1 | 1 | 1 | 0 |
| 7 | 7 | 7 | 0 |
| 10 | 0 | 1 | -1 |
| 111 | 1 | 3 | -2 |
| 123 | 6 | 6 | 0 |
| 234 | 24 | 9 | 15 |
| 105 | 0 | 6 | -6 |
| 4421 | 32 | 11 | 21 |
| 999 | 729 | 27 | 702 |
| 99999 | 59049 | 45 | 59004 |
| 100000 | 0 | 1 | -1 |

---

## Important Concepts Learned

- Mathematical digit extraction
- Modulo operator
- Integer division
- While loop
- Additive identity
- Multiplicative identity
- Recursion
- Base condition
- Recursive call stack
- Character to integer conversion
- Edge case handling
- Space complexity optimization
- Understanding problem constraints

---

## Interview Questions and Answers

### Q1. Why initialize product with 1?

Because 1 is the multiplicative identity.

Multiplying any number by 1 preserves its value.

### Q2. Why initialize sum with 0?

Because 0 is the additive identity.

Adding zero does not change the value.

### Q3. What happens if product is initialized with 0?

The product remains zero regardless of the digits.

### Q4. How do we extract the last digit?

Using the modulo operator:

```java
int digit = n % 10;
```

### Q5. How do we remove the last digit?

Using integer division:

```java
n /= 10;
```

### Q6. Why is the time complexity O(log n)?

Because n is divided by 10 in every iteration.

The loop executes once for every digit.

### Q7. Why is auxiliary space O(1)?

Because the algorithm uses only a fixed number
of variables.

### Q8. Can the output be negative?

Yes.

When the sum of digits is greater than their
product, the result is negative.

### Q9. What happens if a digit is zero?

The product becomes zero.

The sum calculation must still continue.

### Q10. Why don't we preserve the original number?

Because we only need individual digits.

No comparison with the original number is required.

### Q11. Does the order of processing digits matter?

No.

Addition and multiplication are commutative.

Processing digits from left to right or right
to left produces the same result.

### Q12. Can we solve this problem using recursion?

Yes.

However, recursion requires additional call
stack memory.

### Q13. What is the recursive base condition?

```java
if (n == 0) {
    return product - sum;
}
```

### Q14. Can integer overflow occur?

Not under the given constraints.

The maximum digit product within the allowed
input range is:

9 × 9 × 9 × 9 × 9 = 59049

This fits within the Java int range.

### Q15. Why is the mathematical approach preferred?

It avoids String conversion and recursive
stack memory.

It provides O(log n) time and O(1)
auxiliary space.

### Q16. Does Java support tail recursion optimization?

Java does not guarantee tail-call optimization.

Recursive calls may consume additional stack memory.

### Q17. What if the input itself is zero?

The original problem guarantees n >= 1.

If zero were allowed, we would need to handle
it separately because its only digit is zero.

The expected result would be:

0 - 0 = 0

### Q18. Can we use a do-while loop?

Yes.

A do-while loop executes at least once and
can naturally process the digit of input zero.

### Q19. What is the difference between / and %?

/ returns the quotient.

% returns the remainder.

Example:

234 / 10 = 23
234 % 10 = 4

### Q20. Does modifying n affect the caller's variable?

No.

Java passes primitive values by value.

The method receives a copy of the integer.

---

## Related LeetCode Problems

1. Palindrome Number – 9
2. Reverse Integer – 7
3. Add Digits – 258
4. Happy Number – 202
5. Count the Digits That Divide a Number – 2520
6. Difference Between Element Sum and Digit Sum – 2535
7. Find Numbers with Even Number of Digits – 1295
8. Sum of Digits of String After Convert – 1945

---

## Quick Revision

Initialize:

product = 1
sum = 0

Extract digit:

digit = n % 10

Update product:

product *= digit

Update sum:

sum += digit

Remove digit:

n /= 10

Return:

product - sum

Time Complexity: O(log n)

Auxiliary Space Complexity: O(1)

---

## Key Takeaway

Understanding mathematical identities,
digit extraction and problem constraints
helps develop efficient algorithms without
unnecessary data structures.

The optimized solution was independently
implemented without any logical errors.

---

## Progress

Day 80 of 100 Days of Code

Language: Java

Difficulty: Easy

Approach: Optimized Mathematics

GitHub:
https://github.com/Bharat-Singh97/JAVA-WorkSpace
