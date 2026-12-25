# 11. Container With Most Water

**LeetCode Problem:** [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/)  
**Difficulty:** Medium  
**Pattern:** Two Pointers  
**Language:** Java  
**Status:** Solved ✅

---

## Problem Statement

You are given an integer array `height` of length `n`. Each element represents a vertical line drawn at position `i` with a height of `height[i]`.

Find two lines that, together with the x-axis, form a container that can store the maximum amount of water.

Return the maximum amount of water the container can store.

**Note:** The container cannot be slanted.

## Examples

**Example 1:**

```text
Input:  height = [1,8,6,2,5,4,8,3,7]
Output: 49
Explanation: The maximum water container has:
Height = min(8, 7) = 7
Width = 8 - 1 = 7
Area = 7 * 7 = 49
```

**Example 2:**

```text
Input:  height = [1,1]
Output: 1
```

## Approach: Two Pointers

Use two pointers to calculate the maximum water container efficiently.

- Initialize `left` at the beginning of the array.
- Initialize `right` at the end of the array.
- Calculate the current container's height using the minimum of both heights.
- Calculate the width using the distance between the two pointers.
- Calculate the current water area.
- Update the maximum water area.
- Move the pointer pointing to the shorter line because the shorter line limits the water capacity.
- Repeat until both pointers meet.

## Java Solution

```java
class Solution {
    public int maxArea(int[] height) {

        int maxWater = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {

            int ht = Math.min(height[left], height[right]);
            int width = right - left;

            int currWater = ht * width;

            maxWater = Math.max(maxWater, currWater);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }
}
```

## Dry Run

**Input:**

```text
height = [1,8,6,2,5,4,8,3,7]
```

| Left | Right | Height | Width | Area | Max Water |
|---:|---:|---:|---:|---:|---:|
| 0 | 8 | 1 | 8 | 8 | 8 |
| 1 | 8 | 7 | 7 | 49 | 49 |
| 1 | 7 | 3 | 6 | 18 | 49 |
| 1 | 6 | 8 | 5 | 40 | 49 |
| 1 | 5 | 4 | 4 | 16 | 49 |
| 1 | 4 | 5 | 3 | 15 | 49 |
| 1 | 3 | 2 | 2 | 4 | 49 |
| 1 | 2 | 6 | 1 | 6 | 49 |

**Final Output:**

```text
49
```

## Complexity Analysis

**Time Complexity:** `O(n)`

- Each pointer moves toward the other pointer.
- Every array element is visited at most once.

**Space Complexity:** `O(1)`

- Only a few variables are used.
- No additional data structure is required.

## Key Takeaways

- This problem uses the Two Pointers pattern.
- The shorter line determines the maximum possible water height.
- Moving the shorter pointer gives a chance to find a larger container.
- The algorithm avoids checking every possible pair.
- Two Pointers reduce the brute-force `O(n²)` approach to `O(n)`.

---

**Learning:** Practiced the Two Pointers technique to optimize a brute-force solution from `O(n²)` to `O(n)` time complexity.