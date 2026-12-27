# 3. Longest Substring Without Repeating Characters

**LeetCode Problem:** [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)  
**Difficulty:** Medium  
**Pattern:** Sliding Window + HashSet  
**Language:** Java  
**Status:** Solved ✅

---

## Problem Statement

Given a string `s`, find the length of the longest substring that contains no repeating characters.

A substring is a contiguous sequence of characters within a string.

Return the maximum length of such a substring.

## Examples

**Example 1:**

```text
Input:  s = "abcabcbb"
Output: 3

Explanation:
The longest substring without repeating characters is "abc".
Its length is 3.
```

**Example 2:**

```text
Input:  s = "bbbbb"
Output: 1

Explanation:
The longest substring without repeating characters is "b".
Its length is 1.
```

**Example 3:**

```text
Input:  s = "pwwkew"
Output: 3

Explanation:
The longest substring without repeating characters is "wke".
Its length is 3.

Note: "pwke" is a subsequence, not a substring.
```

## Approach: Sliding Window Using HashSet

Use the Sliding Window technique with a HashSet to maintain a window containing only unique characters.

**Steps:**

1. Initialize `maxLength` to store the maximum substring length.
2. Create a HashSet to store unique characters.
3. Initialize two pointers, `left` and `right`, to represent the sliding window.
4. Traverse the string using the `right` pointer.
5. Get the current character using `charAt(right)`.
6. If the character already exists in the HashSet:
   - Remove characters from the left side of the window.
   - Increment the `left` pointer.
   - Continue until the duplicate character is removed.
7. Add the current character to the HashSet.
8. Calculate the current window length using `right - left + 1`.
9. Update `maxLength` if the current window is longer.
10. Return `maxLength`.

## Java Solution

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {

        int maxLength = 0;

        HashSet<Character> set = new HashSet<>();

        int left = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            int length = right - left + 1;

            maxLength = Math.max(maxLength, length);
        }

        return maxLength;
    }
}
```

## Dry Run

**Input:**

```text
s = "abcabcbb"
```

| Right | Character | Left | Current Window | Max Length |
|---:|:---:|---:|---|---:|
| 0 | a | 0 | a | 1 |
| 1 | b | 0 | ab | 2 |
| 2 | c | 0 | abc | 3 |
| 3 | a | 1 | bca | 3 |
| 4 | b | 2 | cab | 3 |
| 5 | c | 3 | abc | 3 |
| 6 | b | 5 | cb | 3 |
| 7 | b | 7 | b | 3 |

**Final Output:**

```text
3
```

**Longest Substring:** `"abc"`

## Complexity Analysis

**Time Complexity:** `O(n)`

- The right pointer traverses the string once.
- The left pointer also moves forward at most `n` times.
- HashSet insertion, deletion and lookup take `O(1)` average time.

**Space Complexity:** `O(min(n, charset))`

- HashSet stores unique characters within the current window.
- The maximum number of stored characters is limited by the string length and character set size.

Here, `n` represents the length of the input string.

## Key Takeaways

- Practiced the Sliding Window pattern.
- Used HashSet to maintain unique characters.
- Understood how two pointers manage a dynamic window.
- Learned how to remove duplicate characters while maintaining a valid window.
- Used `right - left + 1` to calculate the current window length.
- Optimized the brute-force approach from `O(n²)` to `O(n)`.

---

**Learning:** Practiced the Variable Size Sliding Window technique using HashSet to find the longest substring without repeating characters efficiently.