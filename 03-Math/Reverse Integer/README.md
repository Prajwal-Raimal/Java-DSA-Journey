7. Reverse Integer

LeetCode Problem: 7. Reverse Integer
Difficulty: Medium
Pattern: Math (Digit Manipulation)
Language: Java
Status: Solved ✅

Problem Statement

Given a signed 32-bit integer x, return the integer obtained by reversing its digits.

If reversing the integer causes the result to go outside the signed 32-bit integer range:

[-2^31, 2^31 - 1]

Return 0.

Note: You are not allowed to use 64-bit integers to handle overflow.

Examples

Example 1:

Input:  x = 123
Output: 321

Explanation:
Reverse the digits of 123 to get 321.

Example 2:

Input:  x = -123
Output: -321

Explanation:
Reverse the digits while preserving the negative sign.

Example 3:

Input:  x = 120
Output: 21

Explanation:
Leading zeros are removed automatically.

Approach: Mathematical Digit Manipulation

Use the modulo (%) and division (/) operators to extract digits and reverse the integer.

Steps:

Initialize reverse = 0 to store the reversed number.

Run a while loop until x becomes 0.

Extract the last digit using x % 10.

Check whether adding the digit would cause integer overflow or underflow.

If overflow or underflow occurs, return 0.

Update the reversed number using reverse * 10 + digit.

Remove the last digit from x using x / 10.

Repeat until all digits are processed.

Return the reversed integer.

Java Solution

class Solution {
    public int reverse(int x) {

        int reverse = 0;

        while (x != 0) {

            int digit = x % 10;

            // Check for overflow
            if (reverse > Integer.MAX_VALUE / 10 ||
                (reverse == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check for underflow
            if (reverse < Integer.MIN_VALUE / 10 ||
                (reverse == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reverse = reverse * 10 + digit;

            x = x / 10;
        }

        return reverse;
    }
}

Dry Run

Input:

x = 123

Iteration

x

Digit (x % 10)

Reverse

Updated x

1

123

3

3

12

2

12

2

32

1

3

1

1

321

0

Final Output:

321

Overflow and Underflow Handling

A Java int supports values within this range:

Integer.MAX_VALUE =  2147483647
Integer.MIN_VALUE = -2147483648

Before calculating:

reverse = reverse * 10 + digit;

We must check whether the next operation will exceed these limits.

Overflow condition:

if (reverse > Integer.MAX_VALUE / 10 ||
    (reverse == Integer.MAX_VALUE / 10 && digit > 7)) {
    return 0;
}

Underflow condition:

if (reverse < Integer.MIN_VALUE / 10 ||
    (reverse == Integer.MIN_VALUE / 10 && digit < -8)) {
    return 0;
}

Why 7 and -8?

The maximum integer ends with 7.

The minimum integer ends with -8.

If the reversed value reaches the boundary, the final digit must not exceed these limits.

This check prevents overflow without using long.

Complexity Analysis

Time Complexity: O(log₁₀ |x|)

Each iteration processes one digit.

A number with d digits requires d iterations.

Therefore, the time complexity is proportional to the number of digits.

Space Complexity: O(1)

Only a fixed number of variables are used.

No additional data structures are required.

Key Takeaways

Practiced the Math (Digit Manipulation) pattern.

Learned how to extract digits using % 10.

Learned how to remove digits using / 10.

Understood how to reverse a number mathematically.

Learned how to handle negative integers.

Understood integer overflow and underflow conditions.

Used Integer.MAX_VALUE and Integer.MIN_VALUE for boundary checking.

Solved the problem without using long or converting the number into a String.

Learning: Practiced mathematical digit manipulation and learned how to reverse a signed integer safely while handling 32-bit integer overflow and underflow.