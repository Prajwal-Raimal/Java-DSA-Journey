
# Two Sum

## Problem Description

Given an array of integers `nums` and an integer `target`, return the indices of the two numbers such that they add up to the target.

You may assume that each input has exactly one solution, and you may not use the same element twice.

## Example

**Example 1:**

Input:
```text
nums = [2, 7, 11, 15]
target = 9
```

Output:
```text
[0, 1]
```

Explanation:

Because nums[0] + nums[1] = 2 + 7 = 9.

**Example 2:**

Input:
```text
nums = [3, 2, 4]
target = 6
```

Output:
```text
[1, 2]
```

**Example 3:**

Input:
```text
nums = [3, 3]
target = 6
```

Output:
```text
[0, 1]
```

## Approach: Brute Force

### Algorithm

1. Iterate through the array using the first loop.
2. Use a second loop starting from `i + 1`.
3. Calculate the sum of `nums[i] + nums[j]`.
4. If the sum equals the target, return the indices `[i, j]`.
5. If no pair is found, return `[-1, -1]`.

## Java Solution

```java
class Solution {
    public int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }

        return new int[] { -1, -1 };
    }
}
```

## Dry Run

Input:
```text
nums = [2, 7, 11, 15]
target = 9
```

| i | j | nums[i] | nums[j] | Sum | Result |
|---|---|---|---|---|---|
| 0 | 1 | 2 | 7 | 9 | Found |

Since `2 + 7 = 9`, return `[0, 1]`.

## Complexity Analysis

**Time Complexity: O(n²)**

- Outer loop runs n times.
- Inner loop checks the remaining elements.
- Therefore, nested loops result in O(n²) time complexity.

**Space Complexity: O(1)**

- No additional data structure is used.
- Only a constant amount of extra space is required.

## Pattern / Technique

- Data Structure: Array
- Pattern: Brute Force
- Technique: Nested Loops
- Difficulty: Easy

## Key Learning

- Array traversal using nested loops.
- Comparing pairs of elements.
- Returning array indices.
- Understanding time and space complexity.

## LeetCode

Problem: [Two Sum - LeetCode 1](https://leetcode.com/problems/two-sum/)
