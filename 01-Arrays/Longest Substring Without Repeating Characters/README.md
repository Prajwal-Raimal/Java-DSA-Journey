# LeetCode 3. Longest Substring Without Repeating Characters

**Difficulty:** Medium  
**Problem Link:** [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)  
**Pattern:** Sliding Window + HashSet  
**Language:** Java  
**Status:** Solved ✅

---

## 📌 Problem Description

Given a string `s`, find the length of the longest substring without repeating characters.

A substring is a contiguous sequence of characters within a string.

### Examples

**Example 1:**
```text
Input: s = "abcabcbb"
Output: 3
Explanation: The longest substring is "abc".
```

**Example 2:**
```text
Input: s = "bbbbb"
Output: 1
Explanation: The longest substring is "b".
```

**Example 3:**
```text
Input: s = "pwwkew"
Output: 3
Explanation: The longest substring is "wke".
```

---

## 💡 Approach: Sliding Window + HashSet

We use the **Sliding Window** technique with a `HashSet` to maintain a substring containing only unique characters.

### Algorithm

1. Initialize `maxLength = 0` to store the maximum substring length.
2. Create a `HashSet<Character>` to store unique characters.
3. Initialize two pointers: `left = 0` and `right = 0`.
4. Traverse the string using the `right` pointer.
5. If the current character already exists in the set:
   - Remove the character at the `left` pointer.
   - Increment `left`.
   - Continue until the duplicate character is removed.
6. Add the current character to the set.
7. Calculate the current window length using:

   `length = right - left + 1`

8. Update `maxLength` if the current window is larger.
9. Return `maxLength`.

---

## 💻 Java Solution

```java
import java.util.HashSet;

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

---

## 🔍 Dry Run

**Input:** `s = "abcabcbb"`

| Right | Character | Current Window | Max Length |
|---:|:---:|:---:|---:|
| 0 | a | a | 1 |
| 1 | b | ab | 2 |
| 2 | c | abc | 3 |
| 3 | a | bca | 3 |
| 4 | b | cab | 3 |
| 5 | c | abc | 3 |
| 6 | b | cb | 3 |
| 7 | b | b | 3 |

**Output:** `3`

---

## ⏱️ Complexity Analysis

**Time Complexity: O(n)**

- The `right` pointer traverses the string once.
- The `left` pointer also moves forward at most `n` times.
- Therefore, the overall time complexity is O(n).

**Space Complexity: O(min(n, k))**

- The HashSet stores unique characters in the current window.
- `n` = Length of the string.
- `k` = Size of the character set.

---

## 📚 Key Learnings

- Understanding the Sliding Window technique.
- Using two pointers to maintain a valid window.
- Using HashSet to identify duplicate characters.
- Removing elements dynamically when duplicates occur.
- Calculating window size using `right - left + 1`.

---

**Pattern:** Sliding Window (Variable Size)  
**Data Structure:** HashSet  
**Time Complexity:** O(n)  
**Space Complexity:** O(min(n, k))  

**LeetCode Problem #3 Successfully Solved!** ✅