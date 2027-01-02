# Algorithm: Second Largest Digit in a String

### Algorithm Steps

1. Take the given string `s` as input.
2. Use `replaceAll("[^0-9]", "")` to remove all non-digit characters from the string.
3. Initialize `largest = -1`.
4. Initialize `secondlargest = -1`.
5. Run a for loop to traverse each character of the digits string.
6. Convert each character into an integer using `charAt(i) - '0'`.
7. Check if the current digit is greater than `largest`:
   - Update `secondlargest = largest`.
   - Update `largest = digit`.
8. Otherwise, check if the current digit is smaller than `largest` but greater than `secondlargest`:
   - Update `secondlargest = digit`.
9. After completing the loop, return `secondlargest`.

---

### Dry Run / Calculation

**Input:**

`s = "dfa12321afd"`

**Step 1: Remove all alphabets.**

```java
digits = "12321";
```

**Step 2: Initialize variables.**

```java
largest = -1;
secondlargest = -1;
```

**Step 3: Loop Calculation.**

| i | digit | largest | secondlargest |
|---|---|---|---|
| 0 | 1 | 1 | -1 |
| 1 | 2 | 2 | 1 |
| 2 | 3 | 3 | 2 |
| 3 | 2 | 3 | 2 |
| 4 | 1 | 3 | 2 |

**Step 4: Final Values.**

```java
largest = 3;
secondlargest = 2;
```

**Step 5: Return the result.**

```java
return secondlargest;
```

**Output:**

```text
2
```

---

### Complexity Analysis

- **Time Complexity:** O(n) – The string is traversed once.
- **Space Complexity:** O(n) – A new string is created using `replaceAll()`.

---

### Important Concepts Used

1. `replaceAll()` – Removes non-digit characters.
2. `charAt(i)` – Accesses a character from the string.
3. `- '0'` – Converts a numeric character into an integer.
4. `if-else` – Compares digits to find the largest and second largest.
5. `for loop` – Traverses each digit in the string.
