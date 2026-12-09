# Day 43 - Remove Duplicates from Sorted Array II

## 📌 Problem Details

- **LeetCode:** [80. Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/)
- **Difficulty:** Medium
- **Pattern:** Array / Two Pointers
- **Language:** Java

## 📝 Problem Statement

Given a sorted integer array `nums`, remove duplicates in-place
such that each unique element appears at most twice.

Return the number of valid elements remaining after removing
the extra duplicates.

The relative order of the elements must remain unchanged.

## Examples

### Example 1

Input: nums = [1,1,1,2,2,3]

Output: 5

Modified Array: [1,1,2,2,3]

### Example 2

Input: nums = [0,0,1,1,1,1,2,3,3]

Output: 7

Modified Array: [0,0,1,1,2,3,3]

---

## 1️⃣ Approach 1: Brute Force (Extra Array)

### Logic

- Create a temporary array of the same size.
- Traverse the original sorted array.
- Allow each element to appear at most twice.
- Skip unnecessary duplicate elements.
- Copy the valid elements back into the original array.
- Return the total number of valid elements.

### Java Code

```java
class Solution {
    public int removeDuplicates(int[] nums) {

        int n = nums.length;

        // Create a temporary array
        int[] temp = new int[n];

        // Track the next valid position
        int index = 0;

        // Traverse the original array
        for (int i = 0; i < n; i++) {

            // Allow each element at most twice
            if (index < 2 || nums[i] != temp[index - 2]) {

                temp[index] = nums[i];
                index++;
            }
        }

        // Copy valid elements into the original array
        for (int i = 0; i < index; i++) {
            nums[i] = temp[i];
        }

        return index;
    }
}
```

### Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

### Drawbacks

- Requires an additional array.
- Requires another traversal to copy valid elements.
- Does not satisfy the constant auxiliary space requirement.

---

## 2️⃣ Approach 2: Optimized (Two Pointers)

### Logic

- If the array contains two or fewer elements,
  return its length.
- Initialize `index = 2` to track the next valid position.
- Start traversing the array from the third element.
- Compare the current element with `nums[index - 2]`.
- If both elements are different, insert the current
  element at the next valid position.
- Otherwise, skip the duplicate element.
- Return the total number of valid elements.

### Java Code (Original LeetCode Solution)

```java
class Solution {
    public int removeDuplicates(int[] nums) {

        // Agar array mein 2 ya usse kam elements hain
        // toh sabhi elements valid hain
        if (nums.length <= 2) {
            return nums.length;
        }

        // index batayega ki next valid element
        // kis position par store karna hai
        int index = 2;

        // Array ko third element se traverse karenge
        for (int i = 2; i < nums.length; i++) {

            // Current element ko uske 2 positions
            // pehle wale element se compare karo
            if (nums[i] != nums[index - 2]) {

                // Agar different hai toh current element
                // valid hai, ise correct position par rakho
                nums[index] = nums[i];

                // Next valid element ke liye index badhao
                index++;
            }
        }

        // Unique elements ki total count return karo
        return index;
    }
}
```

### Dry Run

Input: nums = [1,1,1,2,2,3]

Initial index = 2

| i | nums[i] | nums[index - 2] | Action | Updated index |
|---|---------|-----------------|--------|---------------|
| 2 | 1 | 1 | Skip | 2 |
| 3 | 2 | 1 | Insert | 3 |
| 4 | 2 | 1 | Insert | 4 |
| 5 | 3 | 2 | Insert | 5 |

Final valid array: [1,1,2,2,3]

Output: 5

### Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

### Advantages

- No additional array required.
- Modifies the original array in-place.
- Requires only a single traversal.
- Satisfies the problem constraints.

---

## 📊 Complexity Comparison

| Parameter | Brute Force | Optimized |
|-----------|-------------|-----------|
| Technique | Extra Array | Two Pointers |
| Time Complexity | O(n) | O(n) |
| Space Complexity | O(n) | O(1) |
| Extra Array | Required | Not Required |
| Array Traversals | Two | One |
| Meets Space Constraint | No | Yes |

---

## 💡 Concepts Learned

- Array Traversal
- Two Pointer Technique
- Duplicate Handling
- In-place Array Modification
- Sorted Array Properties
- Edge Case Handling
- Space Complexity Optimization

## 📚 Key Learning

Using the Two Pointer technique, we can remove extra
duplicates without using an additional array.

The optimized approach reduces auxiliary space complexity
from O(n) to O(1), while maintaining O(n) time complexity.

ode
