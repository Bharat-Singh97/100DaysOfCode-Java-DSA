# 🚀 Day 97 – Excel Sheet Column Number (171)

## 1. Problem Information

- Problem: Excel Sheet Column Number
- Problem Number: 171
- Platform: LeetCode
- Difficulty: Easy
- Language: Java
- Topics: String, Mathematics, Character Conversion,
  Bijective Base-26, Horner's Method

Problem Link:
https://leetcode.com/problems/excel-sheet-column-number/

---

## 2. Problem Statement

Given a string columnTitle representing a column
title as it appears in an Excel sheet, return
its corresponding column number.

For example:

A  -> 1
B  -> 2
C  -> 3
...
Z  -> 26
AA -> 27
AB -> 28
...
AZ -> 52
BA -> 53
...
ZZ -> 702
AAA -> 703

---

## 3. Examples

Example 1:

Input: columnTitle = "A"
Output: 1

Example 2:

Input: columnTitle = "AB"
Output: 28

Example 3:

Input: columnTitle = "ZY"
Output: 701

Example 4:

Input: columnTitle = "ABC"
Output: 731

---

## 4. Constraints

- 1 <= columnTitle.length <= 7
- columnTitle consists of uppercase English letters.
- The valid column title range is from "A"
  to "FXSHRXW".

The corresponding result fits within
the Java int range.

---

## 5. Understanding Excel Column Numbering

Excel uses a modified base-26 number system
known as the Bijective Base-26 Number System.

There are 26 uppercase English letters.

Each letter represents a value from 1 to 26.

A = 1
B = 2
C = 3
...
Z = 26

Unlike the decimal number system, this system
does not have a digit representing zero.

After Z, the next column is AA.

Z  = 26
AA = 27
AB = 28

---

## 6. Decimal vs Bijective Base-26

Decimal Number System:

123 = 1 * 10^2 + 2 * 10^1 + 3 * 10^0

    = 100 + 20 + 3

    = 123

Excel Column Number System:

ABC = 1 * 26^2 + 2 * 26^1 + 3 * 26^0

    = 676 + 52 + 3

    = 731

| Property | Decimal | Excel Column Numbering |
|----------|---------|------------------------|
| Base     | 10      | 26                     |
| Symbols  | 0-9     | A-Z                    |
| Values   | 0-9     | 1-26                   |
| Zero digit | Available | Not available      |

---

## 7. Character to Integer Conversion

Java char represents a UTF-16 code unit.

For uppercase English letters, the Unicode
values match their ASCII values.

| Character | Numerical Value | Alphabetical Position |
|-----------|-----------------|-----------------------|
| A         | 65              | 1                     |
| B         | 66              | 2                     |
| C         | 67              | 3                     |
| D         | 68              | 4                     |
| Z         | 90              | 26                    |

Suppose:

```java
char ch = 'C';

System.out.println((int) ch);
```

Output:

67

This gives the numerical character value,
not its alphabetical position.

---

## 8. How to Calculate Alphabetical Position?

Formula:

```java
ch - 'A' + 1
```

Example:

ch = 'C'

'C' - 'A' + 1

= 67 - 65 + 1

= 3

Therefore:

A -> 1
B -> 2
C -> 3
Z -> 26

---

## 9. Why Do We Add 1?

Without adding 1:

```java
ch - 'A'
```

A -> 0
B -> 1
C -> 2
Z -> 25

However, Excel column numbering starts from 1.

Therefore:

```java
ch - 'A' + 1
```

is the correct expression.

---

## 10. Important Character Conversion Formulas

```java
ch - 'A'
```

Uppercase alphabetical index: 0 to 25.

```java
ch - 'A' + 1
```

Uppercase alphabetical position: 1 to 26.

```java
ch - 'a'
```

Lowercase alphabetical index: 0 to 25.

```java
ch - 'a' + 1
```

Lowercase alphabetical position: 1 to 26.

```java
ch - '0'
```

Converts a digit character from '0' to '9'
into its corresponding integer value.

Example:

'7' - '0' = 7

---

## 11. Ask Yourself Technique

Q. What do we need to calculate?

The numerical value of an Excel column title.

Q. Why multiply by 26?

Because the column numbering system has
26 possible letter values.

Q. How do we calculate a letter's position?

Using ch - 'A' + 1.

Q. Why traverse from left to right?

It allows us to build the result incrementally
without calculating individual powers.

Q. How do we update the result?

result = result * 26 + position

Q. When should we stop?

After processing every character.

Q. What should we return?

The final calculated result.

---

## 12. Approach – Horner's Method

Consider:

columnTitle = "ABC"

Traditional mathematical expression:

1 * 26^2 + 2 * 26 + 3

Using Horner's Method:

(1 * 26 + 2) * 26 + 3

= 28 * 26 + 3

= 731

Instead of calculating each power separately,
we repeatedly multiply the accumulated result
by 26 and add the current letter's position.

General formula:

result = result * 26 + position

This is an efficient way to evaluate
a positional number representation.

---

## 13. Algorithm

1. Initialize result = 0.
2. Traverse the string from left to right.
3. Access the current character.
4. Calculate its alphabetical position.
5. Multiply the previous result by 26.
6. Add the current alphabetical position.
7. Repeat for every character.
8. Return result.

---

## 14. Java Solution

```java
class Solution {
    public int titleToNumber(String columnTitle) {

        int result = 0;

        for (int i = 0; i < columnTitle.length(); i++) {

            result = result * 26
                     + (columnTitle.charAt(i) - 'A' + 1);
        }

        return result;
    }
}
```

---

## 15. Code Explanation

### Initialize Result

```java
int result = 0;
```

Initially, no character has been processed.

Therefore, the accumulated value is zero.

### Traverse the String

```java
for (int i = 0; i < columnTitle.length(); i++)
```

Process every character exactly once.

### Access Current Character

```java
columnTitle.charAt(i)
```

Returns the character at index i.

### Calculate Alphabetical Position

```java
columnTitle.charAt(i) - 'A' + 1
```

Converts the uppercase character into
a value between 1 and 26.

### Update Result

```java
result = result * 26
         + (columnTitle.charAt(i) - 'A' + 1);
```

Multiplying by 26 shifts the previously
processed value by one base-26 position.

Adding the current letter's value completes
the current calculation.

### Return Result

```java
return result;
```

Return the numerical value after processing
all characters.

---

## 16. Dry Run – Example 1

Input:

columnTitle = "BA"

Initially:

result = 0

| Iteration | Character | Position | Calculation | Result |
|-----------|-----------|----------|-------------|--------|
| 1         | B         | 2        | 0 * 26 + 2  | 2      |
| 2         | A         | 1        | 2 * 26 + 1  | 53     |

Output: 53

---

## 17. Dry Run – Example 2

Input:

columnTitle = "ABC"

Initially:

result = 0

| Iteration | Character | Position | Calculation | Result |
|-----------|-----------|----------|-------------|--------|
| 1         | A         | 1        | 0 * 26 + 1  | 1      |
| 2         | B         | 2        | 1 * 26 + 2  | 28     |
| 3         | C         | 3        | 28 * 26 + 3 | 731    |

Output: 731

---

## 18. Dry Run – Example 3

Input:

columnTitle = "XYZ"

X = 24
Y = 25
Z = 26

Iteration 1:

result = 0 * 26 + 24
result = 24

Iteration 2:

result = 24 * 26 + 25
result = 649

Iteration 3:

result = 649 * 26 + 26
result = 16900

Output: 16900

---

## 19. Why Multiply the Previous Result by 26?

Consider:

columnTitle = "AB"

Initially, after processing A:

result = 1

When B is appended, A moves one
position to the left.

Its positional contribution becomes:

1 * 26

Now add B:

1 * 26 + 2 = 28

This is similar to decimal number construction.

If result = 12 and we append digit 3:

result = 12 * 10 + 3
result = 123

The same concept applies to Excel,
but the base is 26 instead of 10.

---

## 20. Why Not Simply Add Alphabetical Positions?

Incorrect approach:

```java
result += columnTitle.charAt(i) - 'A' + 1;
```

For "AB":

1 + 2 = 3

For "BA":

2 + 1 = 3

Both produce the same result.

However:

AB = 28
BA = 53

Character position matters.

Therefore, we must multiply the previous
result by the base before adding the next value.

---

## 21. Why Not Use Math.pow()?

The problem can also be solved using
explicit powers of 26.

For example:

```java
int result = 1 * (int) Math.pow(26, 2)
           + 2 * (int) Math.pow(26, 1)
           + 3 * (int) Math.pow(26, 0);
```

Output: 731

However, Math.pow() returns a double.

```java
System.out.println(Math.pow(26, 2));
```

Output:

676.0

Using Math.pow() introduces explicit power
calculations and floating-point conversions.

Horner's Method avoids these operations.

```java
result = result * 26 + position;
```

Advantages:

- Simple integer arithmetic.
- No explicit power calculations.
- No floating-point conversions.
- Easy to implement.
- Easy to explain and maintain.

Math.pow() is not inherently incorrect.
The iterative approach is simply more suitable
for this integer conversion problem.

---

## 22. Correctness Explanation

Before each iteration, result represents
the numerical value of the already processed
prefix of columnTitle.

When the next character is processed:

1. Multiplying result by 26 shifts the prefix
   by one positional place.

2. Adding the current character's alphabetical
   position incorporates the next character.

Therefore, after every iteration, result
correctly represents the processed prefix.

After the final iteration, the entire string
has been processed.

Hence, result represents the correct
Excel column number.

---

## 23. Time Complexity

Time Complexity: O(N)

Where N = columnTitle.length().

The loop processes every character exactly once.

Each iteration performs constant-time operations:

- Character access
- Integer subtraction
- Integer multiplication
- Integer addition

Therefore:

N iterations * O(1) work = O(N)

---

## 24. Why Not O(log N)?

The expression:

```java
result = result * 26 + position;
```

increases the value of result geometrically.

However, result does not control the loop.

The loop is controlled by i:

```java
i++
```

The index increases by one until
it reaches the string length.

Therefore, the number of iterations
is equal to the string length.

Time complexity remains O(N).

Important:

Do not determine time complexity only
by looking at multiplication or division.

Analyze how many times the algorithm executes
and how much work each iteration performs.

---

## 25. Space Complexity

Auxiliary Space: O(1)

Only a fixed number of integer variables
are required:

- result
- i

No additional arrays, collections,
or recursion are used.

The input string occupies O(N) space,
but existing input memory is not included
in auxiliary space.

Auxiliary space: O(1)
Total space including input: O(N)

---

## 26. Integer Overflow

Java int maximum value:

2147483647

The largest valid input under the
problem's constraints is:

"FXSHRXW"

Its numerical value is:

2147483647

Therefore, int is sufficient for
the valid input range.

For unrestricted column titles, the result
could exceed the int range.

In that situation, long or BigInteger
may be required, depending on the input size.

---

## 27. Edge Cases

| Input     | Expected Output |
|-----------|-----------------|
| A         | 1               |
| B         | 2               |
| Z         | 26              |
| AA        | 27              |
| AB        | 28              |
| AZ        | 52              |
| BA        | 53              |
| ZY        | 701             |
| ZZ        | 702             |
| AAA       | 703             |
| ABC       | 731             |
| XYZ       | 16900           |
| FXSHRXW   | 2147483647      |

Important edge cases:

- Single character.
- Last single-letter column.
- Transition from Z to AA.
- Transition from ZZ to AAA.
- Repeated characters.
- Maximum valid integer result.

---

## 28. Common Mistakes

Mistake 1:

```java
(int) ch
```

Returns the numerical character value,
not its alphabetical position.

Mistake 2:

```java
ch - 'A'
```

Produces zero-based positions instead
of positions from 1 to 26.

Mistake 3:

```java
result += position;
```

Ignores positional weights.

Mistake 4:

```java
result = result * 10 + position;
```

Uses the decimal base instead of base 26.

Mistake 5:

Returning result inside the loop.

This would process only the first character.

Mistake 6:

Assuming the time complexity is O(log N)
because result is multiplied by 26.

Mistake 7:

Using lowercase 'a' for uppercase input.

Mistake 8:

Assuming Math.pow() returns an integer.

---

## 29. 5W1H Technique

WHAT?

Convert an Excel column title into
its corresponding numerical value.

WHY?

Excel uses alphabetic column labels,
which must be mapped to numerical positions.

WHEN?

When converting spreadsheet column labels
into column indices or numerical identifiers.

WHERE?

Spreadsheet software, Excel automation,
data processing, and file conversion tools.

WHO?

Software developers working with spreadsheets,
reports, and data processing applications.

HOW?

Use alphabetical positions and Horner's Method
to calculate the value in a single traversal.

---

## 30. Real-World Applications

### 1. Excel Automation

Convert column labels such as AB or XYZ
into numerical column positions.

### 2. Spreadsheet Processing

Locate specific columns while reading
or processing spreadsheet data.

### 3. Java Backend Applications

Convert spreadsheet column labels while
importing employee, customer, or inventory data.

### 4. Apache POI

Java applications can use Apache POI
to read and manipulate Excel files.

Understanding column numbering helps when
working with spreadsheet cell references.

Apache POI also provides built-in utilities
for column conversion.

Note:

Excel column numbering is one-based,
while many programming APIs use zero-based indices.

For example:

Excel column A = 1

Zero-based column index = 0

### 5. Number System Conversion

The same accumulation technique can be
adapted to decimal, binary, hexadecimal,
and other positional number systems.

---

## 31. Interview Questions and Answers

Q1. Which approach did you use?

I used iterative base-26 conversion
with Horner's Method.

Q2. What is the base of Excel column numbering?

26.

Q3. Why is Excel numbering called Bijective Base-26?

Because its digit values range from 1 to 26
instead of 0 to 25.

Q4. What does (int) 'C' return?

67.

Q5. How do you calculate the alphabetical position?

Using ch - 'A' + 1.

Q6. Why do we add 1?

Excel numbering starts from 1.

Q7. Why multiply the previous result by 26?

To shift the accumulated value
by one base-26 position.

Q8. Why not simply add character positions?

Because character order and positional
weights affect the final value.

Q9. What is Horner's Method?

A technique that evaluates a polynomial
using repeated multiplication and addition.

Q10. What is the time complexity?

O(N), where N is the string length.

Q11. Why is the complexity not O(log N)?

Because the loop processes every character
and the index increases by one.

Q12. What is the auxiliary space complexity?

O(1).

Q13. Does input string memory count as auxiliary space?

No. Auxiliary space measures additional
memory used by the algorithm.

Q14. Can Math.pow() solve this problem?

Yes, but iterative integer arithmetic
avoids explicit powers and conversions.

Q15. What is the return type of Math.pow()?

double.

Q16. What is the result for "ZZ"?

702.

Q17. What is the result for "AAA"?

703.

Q18. Why does the solution traverse left to right?

To build the numerical value incrementally
without separately calculating powers.

Q19. Can we traverse from right to left?

Yes, by maintaining positional weights
starting from 1 and multiplying them by 26.

Care must be taken to avoid integer overflow.

Q20. Why use charAt()?

To access the character at a specific index.

Q21. What happens if the input contains lowercase letters?

The current expression would not correctly
map lowercase letters.

The given problem guarantees uppercase input.

Q22. Can integer overflow occur?

Not for valid inputs under the given constraints.

For unrestricted inputs, overflow is possible.

Q23. Does the solution modify the input string?

No. Java strings are immutable, and the
algorithm only reads their characters.

Q24. Can this approach be used for binary conversion?

Yes. For binary strings, multiply the
previous result by 2 and add the current digit.

Q25. What is the reverse version of this problem?

LeetCode 168: Excel Sheet Column Title.

It converts a numerical column position
into its corresponding Excel column title.

---

## 32. Tricky Java Output Questions

### Question 1

```java
char ch = 'C';

System.out.println((int) ch);
System.out.println(ch - 'A');
System.out.println(ch - 'A' + 1);
```

Output:

67
2
3

Reason:

Casting gives the numerical character value.

Subtraction calculates the zero-based index.

Adding 1 gives the alphabetical position.

### Question 2

```java
System.out.println('Z' - 'A' + 1);
```

Output:

26

### Question 3

```java
System.out.println('A' + 1);
```

Output:

66

Reason:

Java promotes char to int during arithmetic.

### Question 4

```java
System.out.println((char) ('A' + 1));
```

Output:

B

Reason:

The calculated integer value is explicitly
converted back into a character.

### Question 5

```java
System.out.println('A' + 'B');
System.out.println("A" + 'B');
```

Output:

131
AB

Reason:

char + char performs numerical addition.

String + char performs string concatenation.

### Question 6

```java
System.out.println(Math.pow(26, 2));
```

Output:

676.0

Reason:

Math.pow() returns a double.

### Question 7

```java
int result = 1;

result = result * 26 + 2;

System.out.println(result);
```

Output:

28

---

## 33. Interview-Ready Explanation

I solved this problem using an iterative
base-26 conversion approach.

Excel column titles follow a Bijective
Base-26 number system, where each uppercase
letter represents a value from 1 to 26.

I traverse the input string from left to right
and calculate each character's alphabetical
position using ch - 'A' + 1.

Then I multiply the previously accumulated
result by 26 and add the current position.

This approach follows Horner's Method
and avoids explicit power calculations.

The time complexity is O(N) because
every character is processed exactly once.

The auxiliary space complexity is O(1)
because only a fixed number of variables
are required.

---

## 34. Quick Revision

Character numerical value:

(int) 'C' = 67

Zero-based alphabetical index:

'C' - 'A' = 2

One-based alphabetical position:

'C' - 'A' + 1 = 3

Main formula:

result = result * 26 + position

Technique:

Horner's Method

Time Complexity:

O(N)

Auxiliary Space:

O(1)

---

## 35. Key Learnings

- Unicode and ASCII character values.
- Character-to-integer conversion.
- Java numerical promotion.
- Zero-based vs one-based indexing.
- Positional number systems.
- Bijective Base-26 representation.
- Horner's Method.
- Mathematical problem solving.
- String traversal.
- Integer overflow awareness.
- Time and space complexity.
- Independent Java coding.
- Real-world spreadsheet applications.

---

## 36. Related LeetCode Problems

- 168. Excel Sheet Column Title
- 13. Roman to Integer
- 12. Integer to Roman
- 8. String to Integer (atoi)
- 1945. Sum of Digits of String After Convert
- 67. Add Binary

---

## 37. Progress Tracker

Day: 97/100

Problems completed today: 1

Days remaining: 3

Progress: 97%

#100DaysOfCode
#Java
#DSA
#LeetCode
#Mathematics
#String
#ProblemSolving

Author: Bharat Singh Panwar
