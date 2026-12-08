# String with Number at End

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given string  **s**  that is appended with a number at last. The task is to check whether the length of string excluding that number is equal to that number.

 **Examples:** 

```
Input:  s = "geeks5"
Output: 1
Explanation: Length of geeks is 5 and the last number is also 5.
```

```
Input:  s = "geek5"
Output: 0
Explanation: Length of geek is 4 and the last number is 5.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:18:35.960Z  

```java
class Solution {
    int isSame(String s) {
        int n = s.length(), c = 0, num = 0, p = 1;
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch) && c == 0) {
                if (ch != '0') num = (p > n) ? n + 1 : num + (ch - '0') * p;
                if (p <= n) p *= 10;
            } else {
                c++;
            }
        }
        return (c == num && c != n) ? 1 : 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/string-with-numbers-at-its-end5749/1)