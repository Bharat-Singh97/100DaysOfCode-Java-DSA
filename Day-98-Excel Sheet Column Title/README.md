# 🚀 Day 98 - Excel Sheet Column Title

## 100 Days of Code - Java DSA Challenge

Author: Bharat Singh Panwar
Day: 98/100
Difficulty: Easy
Platform: LeetCode
Problem Number: 168

---

## 1. Problem Link

https://leetcode.com/problems/excel-sheet-column-title/

---

## 2. Problem Statement

Given an integer columnNumber, return its corresponding
column title as it appears in an Excel sheet.

Excel column numbering follows this pattern:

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

We need to convert the given integer into its
corresponding Excel column title.

---

## 3. Examples

Example 1:

Input: columnNumber = 1
Output: "A"

Example 2:

Input: columnNumber = 28
Output: "AB"

Example 3:

Input: columnNumber = 701
Output: "ZY"

Example 4:

Input: columnNumber = 731
Output: "ABC"

---

## 4. Constraints

1 <= columnNumber <= 2^31 - 1

The input is a positive integer.

---

## 5. Concepts Covered

- Mathematics
- Bijective Base-26
- Character Conversion
- ASCII-compatible character values
- Modulus Operator
- Integer Division
- StringBuilder
- String Immutability
- Object Mutability
- Logarithmic Time Complexity
- Logarithmic Space Complexity
- Amortized Time Complexity
- Reverse Operation

---

## 6. Understand the Problem

Excel column numbering is different from normal
decimal numbering.

Decimal numbering contains 10 digits:

0, 1, 2, 3, 4, 5, 6, 7, 8, 9

Excel numbering contains 26 symbols:

A, B, C, ..., Z

However, Excel does not have a zero digit.

A represents 1.
Z represents 26.

This system is called Bijective Base-26.

---

## 7. Connection with Day 97

Day 97:
Excel Sheet Column Number (171)

Convert a column title into an integer.

Example:

ABC -> 731

Formula:

result = result * 26 + (ch - 'A' + 1);

Day 98:
Excel Sheet Column Title (168)

Convert an integer into a column title.

Example:

731 -> ABC

Both problems are inverse operations.

---

## 8. Character Conversion

Character to Number:

int position = ch - 'A' + 1;

Example:

char ch = 'C';

position = 67 - 65 + 1;
position = 3;

Number to Character:

char ch = (char) ('A' + position - 1);

Example:

int position = 3;

ch = (char) (65 + 3 - 1);
ch = 'C';

Java uses Unicode characters.

The uppercase English alphabet has character values
that match ASCII.

A = 65
B = 66
C = 67
Z = 90

---

## 9. Why Do We Use Modulus?

Modulus extracts the remainder after division.

For decimal numbers:

123 % 10 = 3

This extracts the rightmost decimal digit.

For Excel columns, we use base 26.

However, Excel uses one-based digits.

Therefore, we first decrement the number.

remainder = (columnNumber - 1) % 26;

This gives a remainder between 0 and 25.

---

## 10. Why Do We Decrement the Number?

Excel numbering starts from 1.

Modulus produces zero-based remainders.

Consider:

columnNumber = 26

Without decrement:

26 % 26 = 0

(char) ('A' + 0) = 'A'

This is incorrect.

With decrement:

columnNumber = 26 - 1 = 25

25 % 26 = 25

(char) ('A' + 25) = 'Z'

This is correct.

Decrementing converts one-based numbering into
zero-based numbering for the current extraction.

It must be performed during every iteration.

---

## 11. Mathematical Explanation

Let N be the current positive column number.

We can represent it as:

N = 26 * q + d

Where:

q = remaining prefix
d = current rightmost digit

The digit d must be between 1 and 26.

Subtracting one:

N - 1 = 26 * q + (d - 1)

Now d - 1 is between 0 and 25.

Therefore:

q = (N - 1) / 26

d - 1 = (N - 1) % 26

This explains why both division and modulus must
operate on the decremented number.

---

## 12. Why Do We Use Division?

Division removes the digit that has already
been extracted.

Example:

columnNumber = 731

After decrement:

730

730 % 26 = 2

Character = 'C'

730 / 26 = 28

Now we process 28 to extract the remaining
characters.

---

## 13. Why Are Characters Extracted in Reverse Order?

Modulus extracts the rightmost digit first.

Example:

731 -> ABC

First extracted character  = C
Second extracted character = B
Third extracted character  = A

Extracted string:

CBA

Expected string:

ABC

Therefore, we reverse the collected characters
before returning the result.

---

## 14. Approach 1 - String Concatenation

We can prepend each extracted character to
an immutable String.

This avoids the final reverse operation.

### Java Code

```java
class Solution {
    public String convertToTitle(int columnNumber) {

        String result = "";

        while (columnNumber > 0) {

            columnNumber--;

            int remainder = columnNumber % 26;

            char ch = (char) ('A' + remainder);

            result = ch + result;

            columnNumber /= 26;
        }

        return result;
    }
}
```

### Example

Input: 731

Iteration 1:

result = 'C' + ""
result = "C"

Iteration 2:

result = 'B' + "C"
result = "BC"

Iteration 3:

result = 'A' + "BC"
result = "ABC"

Output: "ABC"

### Complexity

Let k be the number of generated characters.

Each concatenation creates a new String
containing the combined characters.

Total character-writing work:

1 + 2 + 3 + ... + k

= k * (k + 1) / 2

= O(k²)

Since k grows logarithmically with N:

Time Complexity: O((log N)²)

Peak Auxiliary Space: O(log N)

The cumulative allocation across iterations
can be O((log N)²), but peak live auxiliary
storage is O(log N).

---

## 15. Approach 2 - StringBuilder (My Solution)

Instead of repeatedly creating new Strings,
we use a mutable StringBuilder.

### Algorithm

1. Create an empty StringBuilder.
2. Run a loop while columnNumber is positive.
3. Decrement columnNumber by one.
4. Calculate remainder using modulus 26.
5. Convert the remainder into a character.
6. Append the character to StringBuilder.
7. Divide columnNumber by 26.
8. Repeat until columnNumber becomes zero.
9. Reverse the StringBuilder.
10. Convert it into a String and return.

---

## 16. Java Solution

```java
class Solution {
    public String convertToTitle(int columnNumber) {

        StringBuilder sb = new StringBuilder();

        while (columnNumber > 0) {

            columnNumber--;

            int remainder = columnNumber % 26;

            char ch = (char) ('A' + remainder);

            sb.append(ch);

            columnNumber /= 26;
        }

        return sb.reverse().toString();
    }
}
```

---

## 17. Code Explanation

### Step 1: Create StringBuilder

```java
StringBuilder sb = new StringBuilder();
```

Creates a mutable object to store the extracted
characters efficiently.

### Step 2: Loop Condition

```java
while (columnNumber > 0)
```

Continue until all characters have been extracted.

### Step 3: Decrement

```java
columnNumber--;
```

Adjusts one-based Excel numbering for zero-based
remainder calculation.

### Step 4: Calculate Remainder

```java
int remainder = columnNumber % 26;
```

Extracts the zero-based position of the current
rightmost character.

### Step 5: Character Conversion

```java
char ch = (char) ('A' + remainder);
```

Converts a remainder between 0 and 25 into
a character between A and Z.

### Step 6: Append Character

```java
sb.append(ch);
```

Adds the extracted character to the existing
StringBuilder object.

### Step 7: Integer Division

```java
columnNumber /= 26;
```

Removes the extracted digit and prepares the
remaining number for the next iteration.

### Step 8: Return Result

```java
return sb.reverse().toString();
```

Reverses the extracted characters and converts
the StringBuilder into the required String.

---

## 18. Dry Run - Input 731

Expected Output: ABC

| Iteration | Number | After -- | Remainder | Character | StringBuilder | Next Number |
|-----------|--------|----------|-----------|-----------|---------------|-------------|
| 1 | 731 | 730 | 2 | C | C | 28 |
| 2 | 28 | 27 | 1 | B | CB | 1 |
| 3 | 1 | 0 | 0 | A | CBA | 0 |

Loop terminates.

StringBuilder = CBA

Reverse = ABC

Final Output: ABC

---

## 19. Dry Run - Input 52

Expected Output: AZ

Iteration 1:

columnNumber = 52
columnNumber-- = 51
remainder = 51 % 26 = 25
character = Z
StringBuilder = Z
columnNumber = 51 / 26 = 1

Iteration 2:

columnNumber = 1
columnNumber-- = 0
remainder = 0 % 26 = 0
character = A
StringBuilder = ZA
columnNumber = 0

Reverse ZA -> AZ

Final Output: AZ

---

## 20. Dry Run - Input 703

Expected Output: AAA

| Iteration | Number | After -- | Remainder | Character | Next Number |
|-----------|--------|----------|-----------|-----------|-------------|
| 1 | 703 | 702 | 0 | A | 27 |
| 2 | 27 | 26 | 0 | A | 1 |
| 3 | 1 | 0 | 0 | A | 0 |

StringBuilder = AAA

Final Output: AAA

---

## 21. What Happens Without Decrement?

Incorrect Code:

```java
while (columnNumber > 0) {

    int remainder = columnNumber % 26;

    char ch = (char) ('A' + remainder);

    sb.append(ch);

    columnNumber /= 26;
}
```

Input: 26

Iteration 1:

26 % 26 = 0
Character = A
StringBuilder = A
26 / 26 = 1

Iteration 2:

1 % 26 = 1
Character = B
StringBuilder = AB
1 / 26 = 0

Reverse AB -> BA

Actual Output: BA

Expected Output: Z

Conclusion:

Removing the decrement breaks the mathematical
relationship between Excel digits and remainders.

---

## 22. StringBuilder append() and Reassignment

My original statement was:

```java
sb = sb.append(ch);
```

This is correct but unnecessary.

Preferred statement:

```java
sb.append(ch);
```

StringBuilder is mutable.

The append() method modifies the existing object
and returns a reference to that same object.

Example:

```java
StringBuilder sb = new StringBuilder("A");

StringBuilder temp = sb.append("B");

System.out.println(sb);         // AB
System.out.println(temp);       // AB
System.out.println(sb == temp); // true
```

Both references point to the same StringBuilder.

---

## 23. String vs StringBuilder

| Property | String | StringBuilder |
|----------|--------|---------------|
| Mutability | Immutable | Mutable |
| Modification | New String when content changes | Existing builder modified |
| Repeated concatenation | Can be inefficient | Generally efficient |
| Synchronization | Immutable content | Not synchronized |
| Use Case | Fixed text | Dynamic text construction |

Example:

```java
String s = "A";
s.concat("B");

System.out.println(s); // A
```

The original String does not change.

To retain the result:

```java
s = s.concat("B");
```

StringBuilder example:

```java
StringBuilder sb = new StringBuilder("A");

sb.append("B");

System.out.println(sb); // AB
```

Reassignment is not required.

---

## 24. Time Complexity Analysis

Let N = input columnNumber.

Each iteration approximately divides N by 26.

Example:

731 -> 28 -> 1 -> 0

The number of iterations grows logarithmically.

Let k = number of output characters.

Loop: O(k)

Each append: Amortized O(1)

All append operations: O(k)

Reverse: O(k)

Conversion to String: O(k)

Total:

O(k) + O(k) + O(k)

= O(k)

Since k grows logarithmically with N:

Time Complexity: O(log N)

More specifically:

O(log26 N)

The base of a logarithm is ignored in
Big-O notation.

For a fixed Java int input range, the result
contains at most seven characters.

The logarithmic analysis describes the
generalized growth of the algorithm.

---

## 25. Space Complexity Analysis

Primitive variables:

columnNumber -> O(1)
remainder    -> O(1)
ch           -> O(1)

StringBuilder stores k characters.

k grows logarithmically with N.

StringBuilder storage: O(log N)

Returned String: O(log N)

Auxiliary Space: O(log N)

Output Space: O(log N)

A single object does not necessarily mean
constant space.

The amount of data stored inside the object
must also be considered.

---

## 26. Approach Comparison

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| String Concatenation | O((log N)²) | O(log N) |
| StringBuilder | O(log N) | O(log N) |

StringBuilder is generally preferred for
repeated character construction.

For this particular bounded int problem,
the practical difference is small.

The concept becomes more important when
constructing larger strings.

---

## 27. Edge Cases

| Input | Expected Output | Explanation |
|-------|-----------------|-------------|
| 1 | A | Minimum valid input |
| 25 | Y | Single character |
| 26 | Z | Last single character |
| 27 | AA | First two-character title |
| 28 | AB | Two-character title |
| 52 | AZ | Boundary case |
| 53 | BA | Next prefix |
| 701 | ZY | Near transition |
| 702 | ZZ | Last two-character title |
| 703 | AAA | First three-character title |
| 731 | ABC | Multiple different characters |
| 18278 | ZZZ | Last three-character title |
| 18279 | AAAA | First four-character title |
| 2147483647 | FXSHRXW | Maximum Java int |

---

## 28. Correctness Explanation

At each iteration:

1. Subtracting one adjusts the numbering.
2. Modulus extracts the correct rightmost digit.
3. Character conversion maps that digit to A-Z.
4. Integer division produces the remaining prefix.

Every iteration processes exactly one digit.

The number decreases and eventually reaches zero.

The extracted characters are stored from
right to left.

Reversing them restores the correct order.

Therefore, the algorithm returns the correct
Excel column title for every valid positive input.

---

## 29. Real-World Applications

### 1. Excel Report Generation

Java applications may generate spreadsheet
reports containing hundreds of columns.

Column number 28 corresponds to AB.

This conversion helps when working with
human-readable spreadsheet addresses.

### 2. Apache POI

Apache POI provides spreadsheet utilities
for Java applications.

For example:

```java
CellReference.convertNumToColString(27);
```

Returns:

AB

Important:

Apache POI uses zero-based column indices.

LeetCode uses one-based column numbers.

Therefore, LeetCode column number 28 corresponds
to Apache POI column index 27.

### 3. Custom Identifier Generation

Alphabetic identifiers can be generated using
a similar numbering system.

A, B, ..., Z, AA, AB, ...

### 4. Dynamic Report Headers

Backend applications can generate readable
column labels for exported reports.

### 5. Number System Conversion

This problem strengthens understanding of
modulus, division and positional numbering.

---

## 30. 5W1H Learning Technique

### WHAT?

What is Excel Sheet Column Title?

It converts a positive integer into its
corresponding Excel column label.

### WHY?

Why do we subtract one?

Because Excel uses digits from 1 to 26,
whereas modulus produces values from 0 to 25.

### WHEN?

When can we use this algorithm?

When converting numeric indices into
alphabetic spreadsheet-style identifiers.

### WHERE?

Where can this concept be applied?

Spreadsheet libraries, report generation,
data export and custom identifiers.

### WHO?

Who benefits from understanding this?

Java developers, backend developers,
DSA learners and interview candidates.

### HOW?

How does the algorithm work?

Decrement -> Modulus -> Character Conversion
-> Append -> Division -> Reverse.

---

## 31. Ask Yourself - Interview Questions

### Q1. What is Bijective Base-26?

It is a numbering system with 26 symbols
representing values from 1 to 26.

Unlike standard positional systems,
it does not contain a zero digit.

### Q2. Why is Excel numbering not standard Base-26?

Standard Base-26 uses digit values 0 to 25.

Excel uses digit values 1 to 26.

### Q3. Why do we decrement before modulus?

To convert the current one-based digit
into a zero-based character offset.

### Q4. Why decrement during every iteration?

Every position in Excel numbering follows
the same one-based digit system.

Adjusting only the first iteration is
not sufficient.

### Q5. Why use modulus 26?

Because there are 26 possible alphabetic
characters for each position.

### Q6. Why use division by 26?

To remove the extracted digit and obtain
the remaining prefix.

### Q7. Why do we use a while loop?

The number of characters is not known
before processing the input.

The loop continues until the number
becomes zero.

### Q8. Why use columnNumber > 0?

The valid input is positive.

Zero means there are no remaining digits.

### Q9. Why cast the result to char?

Java promotes char operands to int
during arithmetic operations.

The cast converts the resulting integer
back into a character.

### Q10. What is the range of remainder?

0 to 25 after decrementing the number.

### Q11. Why reverse the StringBuilder?

Characters are extracted from right to left.

Appending stores them in reverse order.

### Q12. Can we avoid reverse()?

Yes.

We can prepend each character using:

result = ch + result;

However, repeated String concatenation
has higher asymptotic time complexity.

### Q13. Can we use StringBuilder.insert(0, ch)?

Yes.

But inserting at the beginning requires
shifting existing characters.

Repeated front insertion takes O(k²) time.

Appending and reversing takes O(k).

### Q14. Why use StringBuilder?

It is mutable and supports efficient
character appending.

### Q15. Is StringBuilder thread-safe?

No.

Its operations are not synchronized.

### Q16. Can we use StringBuffer?

Yes.

StringBuffer provides synchronized methods.

However, synchronization is unnecessary
for this local single-threaded solution.

### Q17. Does append() create a new StringBuilder?

No.

It modifies the existing builder and
returns its reference.

Its internal storage may grow when needed.

### Q18. Why is append() amortized O(1)?

Most append operations write a character
into existing storage.

Occasional capacity expansion requires
allocating and copying storage.

Across many append operations, the average
cost per character is constant.

### Q19. What is the complexity of reverse()?

O(k), where k is the number of characters.

### Q20. What is the complexity of toString()?

O(k), because the resulting String
contains k characters.

### Q21. Why is time complexity O(log N)?

The number is approximately divided
by 26 during every iteration.

### Q22. Why is auxiliary space not O(1)?

StringBuilder stores a growing sequence
of characters.

Its storage depends on the input.

### Q23. Why is auxiliary space not O(N)?

The number of stored characters grows
logarithmically with the input number,
not linearly.

### Q24. What happens without decrement?

The character mapping becomes incorrect.

For example, input 26 produces BA
instead of Z.

### Q25. What is the relationship with LeetCode 171?

LeetCode 171 converts a title into a number.

LeetCode 168 converts a number into a title.

They are inverse operations.

---

## 32. Tricky Java Output Questions

### Question 1

```java
System.out.println('A' + 2);
```

Output:

67

Reason:

Arithmetic promotes char to int.

### Question 2

```java
System.out.println((char) ('A' + 2));
```

Output:

C

Reason:

The cast converts 67 into a character.

### Question 3

```java
String s = "A";

s.concat("B");

System.out.println(s);
```

Output:

A

Reason:

String is immutable and the returned
String was not assigned.

### Question 4

```java
StringBuilder sb = new StringBuilder("A");

sb.append("B");

System.out.println(sb);
```

Output:

AB

Reason:

StringBuilder modifies the existing object.

### Question 5

```java
StringBuilder sb = new StringBuilder("A");

StringBuilder temp = sb.append("B");

System.out.println(sb == temp);
```

Output:

true

Reason:

append() returns the same builder reference.

### Question 6

```java
StringBuilder sb = new StringBuilder("ABC");

String result = sb.reverse().toString();

System.out.println(sb);
System.out.println(result);
```

Output:

CBA
CBA

Reason:

reverse() modifies the existing builder.

### Question 7

```java
int number = 26;

number--;

System.out.println(number % 26);
System.out.println(number / 26);
```

Output:

25
0

Reason:

The adjusted number is 25.

---

## 33. Mistakes I Made During Practice

### Mistake 1: Incorrect Space Complexity

My answer:

O(N)

Correct answer:

O(log N)

Reason:

The number of stored characters increases
logarithmically with the input value.

Learning:

Always analyze the amount of stored data,
not just the number of objects.

### Mistake 2: Incorrect Output Without Decrement

My answer:

Z

Correct answer:

BA

Reason:

Without decrement, the remainder and
quotient calculations are incorrect for
Excel numbering.

Learning:

Always perform a dry run before predicting
the output of modified code.

### Code Improvement: Redundant Reassignment

My original statement:

sb = sb.append(ch);

Improved statement:

sb.append(ch);

Both are correct.

The second is cleaner because StringBuilder
is mutable.

---

## 34. Key Learnings

- Excel uses Bijective Base-26.
- Excel does not contain a zero digit.
- Decrement before modulus and division.
- Modulus extracts the rightmost digit.
- Division removes the extracted digit.
- Character arithmetic produces an int.
- Casting converts the integer into a char.
- StringBuilder is mutable.
- append() returns the same builder reference.
- Repeated String concatenation can be inefficient.
- Reverse restores the correct character order.
- A single object can require nonconstant space.
- Repeated division produces logarithmic growth.

---

## 35. Quick Revision

Problem:
Excel Sheet Column Title (168)

Pattern:
Mathematical Number System Conversion

Formula:

columnNumber--;

remainder = columnNumber % 26;

ch = (char) ('A' + remainder);

columnNumber /= 26;

Data Structure:
StringBuilder

Final Operation:

sb.reverse().toString();

Time Complexity:
O(log N)

Auxiliary Space:
O(log N)

---

## 36. Related Problems

1. Excel Sheet Column Number - LeetCode 171
2. Excel Sheet Column Title - LeetCode 168
3. Roman to Integer - LeetCode 13
4. Integer to Roman - LeetCode 12
5. Base 7 - LeetCode 504
6. Convert a Number to Hexadecimal - LeetCode 405

---

## 37. Challenge Progress

Day: 98/100

Progress: 98%

Remaining Days: 2

Status: Learning Completed

Solution: Independently Written

Approach: Mathematical Conversion + StringBuilder

---

## 38. Final Takeaway

Understanding why a line of code exists is
more important than memorizing the solution.

One missing decrement can completely change
the result.

Consistency + Conceptual Understanding
+ Independent Practice = Better Problem Solving

---

Author: Bharat Singh Panwar

#Java #DSA #100DaysOfCode
