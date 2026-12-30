# 9. Palindrome Number

**LeetCode Problem:** [9. Palindrome Number](https://leetcode.com/problems/palindrome-number/)  
**Difficulty:** Easy  
**Pattern:** Math (Digit Manipulation)  
**Language:** Java  
**Status:** Solved ✅

---

## Problem Statement

Given an integer `x`, return `true` if `x` is a palindrome, otherwise return `false`.

A palindrome number reads the same forward and backward.

## Examples

**Example 1:**

```text
Input:  x = 121
Output: true

Explanation:
121 reads the same from left to right and right to left.
```

**Example 2:**

```text
Input:  x = -121
Output: false

Explanation:
Reversed number becomes -121? No.
The negative sign changes its position, so it is not a palindrome.
```

**Example 3:**

```text
Input:  x = 10
Output: false

Explanation:
Reversed number is 01, which is not equal to 10.
```

## Approach: Mathematical Digit Manipulation

Use mathematical operations to reverse the given integer and compare it with the original number.

**Steps:**

1. Store the original number in a variable `original`.
2. Initialize `rev = 0` to store the reversed number.
3. If the number is negative, return `false` because negative numbers cannot be palindromes.
4. Run a while loop until `x` becomes `0`.
5. Extract the last digit using `x % 10`.
6. Append the extracted digit to the reversed number using `rev * 10 + lastDigit`.
7. Remove the last digit using `x / 10`.
8. Repeat until all digits are processed.
9. Compare the original number with the reversed number.
10. Return `true` if both are equal; otherwise, return `false`.

## Java Solution

```java
class Solution {
    public boolean isPalindrome(int x) {

        int orginal = x;
        int rev = 0;

        if (x < 0) {
            return false;
        }

        while (x > 0) {

            int lastDigit = x % 10;

            rev = (rev * 10) + lastDigit;

            x = x / 10;
        }

        return orginal == rev;
    }
}
```

## Dry Run

**Input:**

```text
x = 121
```

| Iteration | x | Last Digit | Reversed Number | Updated x |
|---:|---:|---:|---:|---:|
| 1 | 121 | 1 | 1 | 12 |
| 2 | 12 | 2 | 12 | 1 |
| 3 | 1 | 1 | 121 | 0 |

**Final Comparison:**

```text
Original Number = 121
Reversed Number = 121

121 == 121

Output: true
```

## Complexity Analysis

**Time Complexity:** `O(log₁₀ n)`

- Each iteration processes one digit.
- A number containing `d` digits requires `d` iterations.
- Therefore, the algorithm takes time proportional to the number of digits.

**Space Complexity:** `O(1)`

- Only a fixed number of variables are used.
- No additional data structures are required.

## Key Takeaways

- Practiced the Math (Digit Manipulation) pattern.
- Learned how to extract digits using `% 10`.
- Learned how to remove digits using `/ 10`.
- Understood how to reverse an integer mathematically.
- Learned why negative numbers cannot be palindromes.
- Used the original number to compare against the reversed number.
- Solved the problem without converting the integer into a String.

---

**Learning:** Practiced mathematical digit manipulation by reversing an integer and comparing it with the original number to determine whether it is a palindrome.