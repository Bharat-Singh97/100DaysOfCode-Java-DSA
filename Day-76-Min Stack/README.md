# Day 76 - Min Stack

## 📌 Problem Details

- **LeetCode:** [155. Min Stack](https://leetcode.com/problems/min-stack/)
- **Difficulty:** Medium
- **Pattern:** Stack / Design / Mathematical Encoding
- **Language:** Java

## 📝 Problem Statement

Design a stack that supports the following operations:

- `MinStack()` - Initialize the stack.
- `push(int val)` - Push an element onto the stack.
- `pop()` - Remove the top element.
- `top()` - Return the top element.
- `getMin()` - Return the minimum element.

All operations are required to run in O(1) time.

## Example

```java
MinStack minStack = new MinStack();

minStack.push(-2);
minStack.push(0);
minStack.push(-3);

minStack.getMin(); // -3
minStack.pop();
minStack.top();    // 0
minStack.getMin(); // -2
```

---

## 1️⃣ Approach 1: Brute Force (Single Stack + Traversal)

### Logic

- Create a stack using Java Collections.
- Insert elements using push().
- Remove elements using pop().
- Return the top element using peek().
- Traverse all stack elements to find the minimum.
- Return the minimum element.

### Java Code

```java
import java.util.Stack;

class MinStack {

    private Stack<Integer> stack;

    // Constructor
    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);
    }

    public void pop() {
        stack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {

        int min = Integer.MAX_VALUE;

        // Traverse all elements to find minimum
        for (int num : stack) {

            if (num < min) {
                min = num;
            }
        }

        return min;
    }
}
```

### Complexity Analysis

- push(): Amortized O(1)
- pop(): O(1)
- top(): O(1)
- getMin(): O(n)
- Total Space Complexity: O(n)
- Additional Space Complexity: O(1)

### Drawbacks

- Every getMin() call requires a complete traversal.
- Does not satisfy the O(1) time requirement for getMin().
- Repeated minimum calculations are inefficient.

---

## 2️⃣ Approach 2: Optimized (Two Stacks)

### Logic

Maintain two stacks:

- `stack`: Stores all elements.
- `minStack`: Stores current and previous minimum elements.

During push():

- Push every element into the main stack.
- Push into minStack if it is empty.
- Also push if the new element is smaller than or equal
  to the current minimum.

During pop():

- Remove the top element from the main stack.
- If the removed element equals the current minimum,
  remove it from minStack as well.

During top():

- Return the top element of the main stack.

During getMin():

- Return the top element of minStack.

### Java Code

```java
import java.util.Stack;

class MinStack {

    // Stores all elements
    private Stack<Integer> stack;

    // Stores current and previous minimums
    private Stack<Integer> minStack;

    // Constructor
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {

        // Insert into main stack
        stack.push(val);

        // Store minimum, including duplicate minimums
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {

        // Remove top element from main stack
        int removed = stack.pop();

        // Remove from minimum stack if required
        if (minStack.peek() == removed) {
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
```

### Dry Run

Stacks are represented from bottom to top.

| Operation | Main Stack | Min Stack | Output |
|-----------|------------|-----------|--------|
| push(-2) | [-2] | [-2] | - |
| push(0) | [-2,0] | [-2] | - |
| push(-3) | [-2,0,-3] | [-2,-3] | - |
| getMin() | [-2,0,-3] | [-2,-3] | -3 |
| pop() | [-2,0] | [-2] | - |
| top() | [-2,0] | [-2] | 0 |
| getMin() | [-2,0] | [-2] | -2 |

### Why Use <= Instead of <?

Consider the following elements:

```java
push(5);
push(2);
push(2);
push(4);
```

Main Stack: [5,2,2,4]

Minimum Stack: [5,2,2]

Duplicate minimum values must also be stored.

Otherwise, removing one occurrence of the minimum
could incorrectly remove the minimum information
while another occurrence still exists.

### Short-Circuit Evaluation

```java
if (minStack.isEmpty() || val <= minStack.peek())
```

If minStack is empty, the first condition becomes true
and Java does not evaluate the second condition.

This prevents EmptyStackException.

### Complexity Analysis

- push(): Amortized O(1)
- pop(): O(1)
- top(): O(1)
- getMin(): O(1)
- Total Space Complexity: O(n)
- Additional Space Complexity: O(n)

### Drawback

An additional stack is required to maintain minimum values.

In the worst case, all elements may be stored in both stacks.

---

## 3️⃣ Approach 3: Advanced (Single Stack + Mathematical Encoding)

### Logic

Instead of maintaining two stacks, use:

- A single Stack<Long>.
- A variable `min` to maintain the current minimum.

When a new minimum is inserted, store an encoded value
instead of the actual value.

This encoded value helps recover the previous minimum
when the current minimum is removed.

### Mathematical Formulas

Encoding a new minimum:

```
encodedValue = 2 * value - min
```

Identifying an encoded top element:

```
top < min
```

Recovering the previous minimum:

```
previousMin = 2 * min - encodedValue
```

### Why Does Mathematical Encoding Work?

Suppose:

```
oldMin = 5
value = 3
```

Since value is smaller than oldMin:

```
encodedValue = 2 * 3 - 5
             = 1
```

Store 1 in the stack and update min to 3.

The encoded value is smaller than the current minimum.

When the encoded value is removed:

```
previousMin = 2 * 3 - 1
            = 5
```

Therefore, the previous minimum can be recovered
without using another stack.

### Java Code

```java
import java.util.Stack;

class MinStack {

    // Single stack for normal and encoded values
    private Stack<Long> stack;

    // Stores the current minimum
    private long min;

    // Constructor
    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int value) {

        // Condition 1: Stack is empty
        if (stack.isEmpty()) {
            stack.push((long) value);
            min = value;
        }

        // Condition 2: Minimum remains unchanged
        else if (value >= min) {
            stack.push((long) value);
        }

        // Condition 3: New minimum found
        else {

            // Store encoded value
            stack.push(2L * value - min);

            // Update current minimum
            min = value;
        }
    }

    public void pop() {

        long removed = stack.pop();

        // Check whether removed value is encoded
        if (removed < min) {

            // Recover previous minimum
            min = 2L * min - removed;
        }
    }

    public int top() {

        long top = stack.peek();

        // Encoded value represents current minimum
        if (top < min) {
            return (int) min;
        }
        else {
            return (int) top;
        }
    }

    public int getMin() {
        return (int) min;
    }
}
```

### Dry Run

| Operation | Calculation | Stored Stack | Min |
|-----------|-------------|--------------|-----|
| push(5) | Normal push | [5] | 5 |
| push(8) | Normal push | [5,8] | 5 |
| push(3) | 2 × 3 - 5 = 1 | [5,8,1] | 3 |
| push(2) | 2 × 2 - 3 = 1 | [5,8,1,1] | 2 |
| push(7) | Normal push | [5,8,1,1,7] | 2 |
| pop() | Remove 7 | [5,8,1,1] | 2 |
| pop() | 2 × 2 - 1 = 3 | [5,8,1] | 3 |
| pop() | 2 × 3 - 1 = 5 | [5,8] | 5 |
| pop() | Remove 8 | [5] | 5 |

### Why Use Long Instead of Integer?

Consider:

```java
push(Integer.MAX_VALUE);
push(Integer.MIN_VALUE);
```

The encoding formula becomes:

```
encodedValue = 2 * (-2147483648) - 2147483647

encodedValue = -6442450943
```

This value exceeds the range of the int data type.

Therefore, Stack<Long> and long min are used
to prevent integer overflow.

### Why Use 2L Instead of 2?

```java
2 * value
```

Multiplication is performed using int arithmetic
and may cause integer overflow.

```java
2L * value
```

Multiplication is performed using long arithmetic,
which safely handles the encoded values.

### Type Casting

Widening conversion:

```java
min = value;
```

Converts int to long automatically.

Explicit casting before autoboxing:

```java
stack.push((long) value);
```

Converts int to long and then boxes it into Long.

Narrowing conversion:

```java
return (int) min;
```

Converts long to int explicitly.

The actual minimum and logical top element are always
original int values, so these return casts are safe.

### Complexity Analysis

- push(): Amortized O(1)
- pop(): O(1)
- top(): O(1)
- getMin(): O(1)
- Total Space Complexity: O(n)
- Additional Space Complexity: O(1)

### Advantages

- No additional stack is required.
- Minimum retrieval takes constant time.
- Previous minimum can be recovered mathematically.
- Additional space is reduced from O(n) to O(1).

---

## 📊 Complexity Comparison

| Parameter | Brute Force | Two Stacks | Mathematical Encoding |
|-----------|-------------|------------|-----------------------|
| push() | O(1)* | O(1)* | O(1)* |
| pop() | O(1) | O(1) | O(1) |
| top() | O(1) | O(1) | O(1) |
| getMin() | O(n) | O(1) | O(1) |
| Total Space | O(n) | O(n) | O(n) |
| Additional Space | O(1) | O(n) | O(1) |
| Number of Stacks | 1 | 2 | 1 |

*push() takes amortized O(1) time because Java Stack
may resize its internal storage.

The two optimized approaches provide constant-time
minimum retrieval. A linked-stack implementation can
be used if strict worst-case O(1) push is required.

---

## 💡 Concepts Learned

- Stack Data Structure
- LIFO Principle
- Java Collections Framework
- Instance Variables
- Constructors
- Encapsulation
- Enhanced For Loop
- push(), pop(), peek(), and isEmpty()
- Autoboxing and Auto-Unboxing
- Widening Type Casting
- Narrowing Type Casting
- Short-Circuit Evaluation
- Duplicate Minimum Handling
- Integer Overflow Prevention
- Mathematical Encoding
- Mathematical Decoding
- Time-Space Trade-off
- Amortized Time Complexity

## 📚 Key Learning

The brute-force approach finds the minimum element
by traversing the entire stack.

The two-stack approach eliminates repeated traversals
by maintaining current and previous minimum values.

The mathematical encoding approach eliminates the
additional stack by storing encoded values and
recovering previous minimums using mathematical formulas.

This problem demonstrates how mathematical techniques
can optimize auxiliary space without increasing
the time complexity of minimum retrieval.
