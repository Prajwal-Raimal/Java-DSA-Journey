# 13. Roman to Integer

**LeetCode Problem:** [13. Roman to Integer](https://leetcode.com/problems/roman-to-integer/)  
**Difficulty:** Easy  
**Pattern:** HashMap + String Traversal  
**Language:** Java  
**Status:** Solved ✅

---

## Problem Statement

Roman numerals are represented using seven different symbols, each having a specific integer value.

| Symbol | Value |
|:---:|---:|
| I | 1 |
| V | 5 |
| X | 10 |
| L | 50 |
| C | 100 |
| D | 500 |
| M | 1000 |

Usually, Roman numerals are written from largest to smallest, from left to right.

However, some numbers use subtraction rules. When a smaller value appears before a larger value, the smaller value is subtracted instead of added.

**Six subtraction combinations:**

- I before V or X represents 4 or 9.
- X before L or C represents 40 or 90.
- C before D or M represents 400 or 900.

Given a Roman numeral string `s`, convert it into an integer.

## Examples

**Example 1:**

```text
Input:  s = "III"
Output: 3

Explanation:
III = 1 + 1 + 1 = 3
```

**Example 2:**

```text
Input:  s = "LVIII"
Output: 58

Explanation:
L = 50
V = 5
III = 3

50 + 5 + 3 = 58
```

**Example 3:**

```text
Input:  s = "MCMXCIV"
Output: 1994

Explanation:
M  = 1000
CM = 900
XC = 90
IV = 4

1000 + 900 + 90 + 4 = 1994
```

## Approach: HashMap + String Traversal

Use a HashMap to store the integer value of each Roman numeral symbol and traverse the string to calculate the final integer.

**Steps:**

1. Create a HashMap containing all seven Roman numeral symbols and their corresponding integer values.
2. Initialize `result = 0` to store the converted integer.
3. Traverse the string using a `for` loop.
4. Get the current character's value using `map.get()`.
5. Check whether the next character exists.
6. Get the next character's value. If there is no next character, assign `0`.
7. Compare the current value with the next value:
   - If the current value is smaller, subtract it from `result`.
   - Otherwise, add it to `result`.
8. Continue until all characters are processed.
9. Return the final result.

## Java Solution

```java
import java.util.*;

class Solution {
    public int romanToInt(String s) {

        Map<Character, Integer> map = Map.of(
            'I', 1, 'V', 5, 'X', 10,
            'L', 50, 'C', 100, 'D', 500, 'M', 1000
        );

        int result = 0;

        for (int i = 0; i < s.length(); i++) {

            int curr = map.get(s.charAt(i));

            int next = (i + 1 < s.length())
                    ? map.get(s.charAt(i + 1))
                    : 0;

            if (curr < next) {
                result -= curr;
            } else {
                result += curr;
            }
        }

        return result;
    }
}
```

## Dry Run

**Input:**

```text
s = "MCMXCIV"
```

| Index | Current | Current Value | Next Value | Operation | Result |
|---:|:---:|---:|---:|---|---:|
| 0 | M | 1000 | 100 | Add | 1000 |
| 1 | C | 100 | 1000 | Subtract | 900 |
| 2 | M | 1000 | 10 | Add | 1900 |
| 3 | X | 10 | 100 | Subtract | 1890 |
| 4 | C | 100 | 1 | Add | 1990 |
| 5 | I | 1 | 5 | Subtract | 1989 |
| 6 | V | 5 | 0 | Add | 1994 |

**Final Output:**

```text
1994
```

## Complexity Analysis

**Time Complexity:** `O(n)`

- Creating the HashMap takes `O(1)` because it contains exactly seven entries.
- The loop traverses the string once.
- Each HashMap lookup takes `O(1)` average time.
- Therefore, the overall time complexity is `O(n)`.

**Space Complexity:** `O(1)`

- The HashMap stores exactly seven Roman numeral symbols.
- Only a fixed number of additional variables are used.
- No extra data structure grows with the input size.

Here, `n` represents the length of the input string.

## Key Takeaways

- Practiced HashMap-based character lookup.
- Learned how to convert Roman numerals into integers.
- Understood the addition and subtraction rules of Roman numerals.
- Used `Map.of()` to create an immutable map.
- Practiced accessing the next character using `i + 1`.
- Learned how to handle the last character safely.
- Solved the problem in linear time using a single traversal.

---

**Learning:** Practiced HashMap and String Traversal techniques to convert Roman numerals into integers efficiently by applying the addition and subtraction rules.