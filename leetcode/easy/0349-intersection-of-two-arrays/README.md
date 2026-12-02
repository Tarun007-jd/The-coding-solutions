# Intersection of Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integer arrays `nums1` and `nums2`, return  *an array of their intersection*. Each element in the result must be  **unique**  and you may return the result in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

```

 **Example 2:** 

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.

```

 

 **Constraints:** 

- 1 <= nums1.length, nums2.length <= 1000
- 0 <= nums1[i], nums2[i] <= 1000

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 61.32%)  
**Memory:** 43.9 MB (beats 98.04%)  
**Submitted:** 2026-12-02T12:40:32.977Z  

```java
import java.util.Arrays;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[] ans = new int[Math.min(n, m)];
        int k = 0;
        for (int i = 0; i < n; i++) {
            boolean found = false;
            for (int j = 0; j < m; j++) {
                if (nums1[i] == nums2[j]) {
                    found = true;
                    break;
                }
            }
            boolean duplicate = false;
            for (int j = 0; j < k; j++) {
                if (ans[j] == nums1[i]) {
                    duplicate = true;
                    break;
                }
            }
            if (found && !duplicate) {
                ans[k++] = nums1[i];
            }
        }
        return Arrays.copyOf(ans, k);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays/)