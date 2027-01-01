### 1. Algorithm

1. Initialize two pointers: `left = 1` and `right = n`.
2. Apply Binary Search using a while loop (`left < right`).
3. Calculate the middle position:
   `mid = left + (right - left) / 2`
4. Check whether the middle version is bad using `isBadVersion(mid)`.
5. If the middle version is bad, update `right = mid`.
6. Otherwise, update `left = mid + 1`.
7. Repeat until `left == right`.
8. Return `left` as the first bad version.

### 2. Steps / Logic

- If `isBadVersion(mid) == true`, search in the left half, including mid.
- If `isBadVersion(mid) == false`, search in the right half.
- Continue reducing the search range until only one version remains.

### 3. Calculation (Example)

Input:
`n = 5, bad = 4`

Initial values:
`left = 1, right = 5`

**Iteration 1:**

`mid = 1 + (5 - 1) / 2 = 3`

Version 3 is GOOD.

Update:
`left = mid + 1 = 4`

**Iteration 2:**

`mid = 4 + (5 - 4) / 2 = 4`

Version 4 is BAD.

Update:
`right = mid = 4`

Now:
`left = 4, right = 4`

Loop stops.

Output: `4`

### 4. LeetCode Conditions

- All versions after the first bad version are also bad.
- Use the predefined `isBadVersion(version)` API.
- Minimize the number of API calls using Binary Search.
- If mid is bad, update `right = mid`.
- If mid is good, update `left = mid + 1`.
- Stop when `left == right`.

### 5. Complexity Analysis

Time Complexity: `O(log n)`

Space Complexity: `O(1)`

### 6. Approach

Binary Search is used to efficiently find the first bad version by eliminating half of the remaining search range in each iteration.
