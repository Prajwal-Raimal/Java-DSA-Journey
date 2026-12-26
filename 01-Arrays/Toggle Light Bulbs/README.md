# 3842. Toggle Light Bulbs

**LeetCode Problem:** [3842. Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/)  
**Difficulty:** Easy  
**Pattern:** Frequency Count (HashMap)  
**Language:** Java  
**Status:** Solved ✅

---

## Problem Statement

You are given an array `bulbs` containing integers between 1 and 100.

There are 100 light bulbs numbered from 1 to 100, and initially, all bulbs are switched off.

For each element `bulbs[i]`:

- If the corresponding bulb is OFF, switch it ON.
- If the corresponding bulb is ON, switch it OFF.

Return a list containing the numbers of all bulbs that remain ON after processing the entire array.

The resulting list must be sorted in ascending order.

## Examples

**Example 1:**

```text
Input:  bulbs = [10,30,20,10]
Output: [20,30]

Explanation:
10 → ON
30 → ON
20 → ON
10 → OFF

Final ON bulbs = [20,30]
```

**Example 2:**

```text
Input:  bulbs = [100,100]
Output: []

Explanation:
100 → ON
100 → OFF

No bulbs remain ON.
```

## Approach: Frequency Count Using HashMap

Use a HashMap to count how many times each bulb number appears in the input array.

**Steps:**

1. Create an empty `HashMap` to store bulb numbers and their frequencies.
2. Traverse the input list.
3. Count the occurrences of each bulb using `getOrDefault()`.
4. Traverse the HashMap entries.
5. If a bulb's frequency is odd, it remains ON.
6. If a bulb's frequency is even, it remains OFF.
7. Sort the resulting list in ascending order.
8. Return the final list.

## Java Solution

```java
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> list = new ArrayList<>();

        Map<Integer, Integer> values = new HashMap<>();

        for (Integer num : bulbs) {
            values.put(num, values.getOrDefault(num, 0) + 1);
        }

        for (Integer num : values.keySet()) {
            if (values.get(num) % 2 != 0) {
                list.add(num);
            }
        }

        Collections.sort(list);

        return list;
    }
}
```

## Dry Run

**Input:**

```text
bulbs = [10,30,20,10]
```

**Step 1: Count frequencies using HashMap**

| Bulb Number | Frequency |
|---:|---:|
| 10 | 2 |
| 30 | 1 |
| 20 | 1 |

**Step 2: Check frequency**

| Bulb | Frequency | Condition | Final State |
|---:|---:|---|---|
| 10 | 2 | Even | OFF |
| 30 | 1 | Odd | ON |
| 20 | 1 | Odd | ON |

**Step 3: Sort the ON bulbs**

```text
[20,30]
```

**Final Output:**

```text
[20,30]
```

## Complexity Analysis

**Time Complexity:** `O(n + k log k)`

- `O(n)` for counting bulb frequencies.
- `O(k)` for checking the frequencies.
- `O(k log k)` for sorting the resulting list.

Here, `n` is the input list length and `k` is the number of distinct bulb numbers.

**Space Complexity:** `O(k)`

- HashMap stores the distinct bulb numbers and their frequencies.
- The result list stores the bulbs that remain ON.

## Key Takeaways

- Practiced the Frequency Count pattern using HashMap.
- Understood how `getOrDefault()` simplifies frequency counting.
- An odd number of toggles means the bulb remains ON.
- An even number of toggles means the bulb remains OFF.
- Used `Collections.sort()` to arrange the final result in ascending order.

---

**Learning:** Practiced HashMap frequency counting and understood how the parity of occurrences determines the final state of toggled elements.