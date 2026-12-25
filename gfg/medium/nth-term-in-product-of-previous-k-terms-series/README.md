# Nth Term of Product Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n** and an array **arr[]** of size **k,** representing the first k terms of a sequence, find the term **F(n)**. Each subsequent term is defined as the product of the previous k terms.

The sequence is defined as follows:

- F(i) = arr[i], for 0 ≤ i < k.
- F(i) = F(i - 1) × F(i - 2) ×... × F(i - k), for i ≥ k.

Here, F(i) represents the term at index i. Since the answer can be very large, return it modulo 109 + 7.

 **Note:** The sequence follows zero-based indexing.

### Examples:
```
Input: n = 5, arr[] = [1, 2]
Output: 32
Explanation: Each term is the product of the previous two terms. The sequence is [1, 2, 2, 4, 8, 32]. Therefore, F5 = 32.
``` ```
Input: n = 5, arr[] = [1, 2, 3]
Output: 648
Explanation: Each term is the product of the previous three terms. The sequence is [1, 2, 3, 6, 36, 648]. Therefore, F5 = 648.
``` ```
Input: n = 7, arr[] = [2, 3]
Output: 408146688
Explanation: The sequence is [2, 3, 6, 18, 108, 1944, 209952, 408146688]. Therefore, F7 = 408146688.
```

## Solution

**Language:** Java  
**Runtime:** 0.48 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:36:10.832Z  

```java
class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] dp = new long[n + 1];

        long prod = 1;
        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            prod = (prod * dp[i]) % MOD;
        }

        dp[k] = prod;

        for (int i = k + 1; i <= n; i++) {
            long sq = (dp[i - 1] * dp[i - 1]) % MOD;
            long inv = modPow(dp[i - k - 1], MOD - 2);
            dp[i] = (sq * inv) % MOD;
        }

        return (int) dp[n];
    }

    private long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1)