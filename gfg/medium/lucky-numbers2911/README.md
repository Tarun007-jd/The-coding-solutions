# Lucky Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer  **n**, find if it is a Lucky Number. Lucky numbers are identified using a elimination process on the infinite sequence of natural numbers (1, 2, 3, 4,...):
    **1.** Remove every 2nd number from the sequence.
    **2.** From the remaining sequence, remove every 3rd number.
    **3.** From the remaining sequence, remove every 4th number, and so on...

This continues indefinitely. 

Return true if n survives the elimination process (is a lucky number). Otherwise, return false.

 **Examples :** 

```
Input: n = 5
Output: false
Explanation: 5 is not a lucky number as it gets deleted in the second iteration.

```

```
Input: n = 19
Output: true
Explanation: 19 is a lucky number because it does not get deleted throughout the process.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T08:31:52.538Z  

```java
class Solution {
  public boolean isLucky(int n) { return check(n, 2); }

  private boolean check(int n, int k) {
    if (k > n) {
      return true;
    }
    if (n % k == 0) {
      return false;
    }
    int nextPos = n - (n / k);
    return check(nextPos, k + 1);
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lucky-numbers2911/1)