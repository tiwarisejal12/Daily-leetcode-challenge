# LeetCode 2053: Kth Distinct String in an Array

## 1. Problem Statement
Given an array of strings `arr` and an integer `k`, return the kth distinct string in the array.

A string is distinct if it appears exactly once.

If fewer than k distinct strings exist, return an empty string `""`.

## 2. Example

Input:
```java
arr = {"a", "b", "c", "b", "c", "d"};
k = 2;
```

Output:
```text
d
```

Explanation:
- a appears once.
- b appears twice.
- c appears twice.
- d appears once.

Distinct strings = [a, d]

The 2nd distinct string is d.

## 3. Algorithm Steps

1. Create a HashMap to store strings and their frequencies.
2. Traverse the array using a for-each loop.
3. Check whether the string exists using containsKey().
4. If it exists, increase its frequency by 1.
5. Otherwise, insert the string with frequency 1.
6. Traverse the original array again.
7. Check whether the frequency is equal to 1.
8. If yes, decrease k by 1.
9. If k becomes 0, return the current string.
10. If no answer is found, return an empty string.

## 4. Dry Run

Input:
```java
arr = {"a", "b", "c", "b", "c", "d"};
k = 2;
```

### First Loop: Frequency Counting

| String | Frequency |
|---|---:|
| a | 1 |
| b | 2 |
| c | 2 |
| d | 1 |

### Second Loop: Finding kth Distinct String

Initial k = 2

| String | Frequency | Distinct? | k |
|---|---:|---|---:|
| a | 1 | Yes | 1 |
| b | 2 | No | 1 |
| c | 2 | No | 1 |
| b | 2 | No | 1 |
| c | 2 | No | 1 |
| d | 1 | Yes | 0 |

When k becomes 0, return d.

Final Output: d

## 5. Java Code

```java
import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // First loop: Count frequency
        for (String s : arr) {
            if (map.containsKey(s)) {
                map.put(s, map.get(s) + 1);
            } else {
                map.put(s, 1);
            }
        }

        // Second loop: Find kth distinct string
        for (String s : arr) {
            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}
```

## 6. Time Complexity

First loop = O(n)

Second loop = O(n)

Total = O(n) + O(n)

Final Time Complexity = O(n)

## 7. Space Complexity

HashMap stores frequencies of strings.

In the worst case, all strings are different.

Final Space Complexity = O(n)

## 8. Concepts Used

1. Array
2. HashMap
3. Frequency Counting
4. For-each Loop
5. Conditional Statements
6. Linear Traversal

## 9. Interview Questions

Q1. Why do we use HashMap?

Answer: To store each string and its frequency.

Q2. Why do we use two loops?

Answer: First loop counts frequencies. Second loop finds the kth distinct string in original order.

Q3. Why do we use map.get(s) == 1?

Answer: Because a distinct string appears exactly once.

Q4. Why do we use k--?

Answer: To count the distinct strings we have visited.

Q5. Why do we return ""?

Answer: When fewer than k distinct strings exist.

## 10. Quick Revision

- First loop → Count frequency.
- Second loop → Find distinct strings.
- map.get(s) == 1 → Check distinct string.
- k-- → Count distinct strings.
- k == 0 → Found the answer.
- return "" → No answer found.

Final Complexity:
- Time: O(n)
- Space: O(n)
