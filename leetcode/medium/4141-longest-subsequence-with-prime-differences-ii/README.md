# Longest Subsequence With Prime Differences II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

A **subsequence** of `nums` is called **good** if the **absolute** difference between every pair of **adjacent** elements in the subsequence is a **prime number**.

In other words, if a subsequence is `[nums[i1], nums[i2],..., nums[ik]]`, where `i1 < i2 <... < ik`, then `abs(nums[ij] - nums[ij-1])` must be prime for every `2 <= j <= k`.

A subsequence consisting of a single element is always considered good.

Return the length of the **longest good subsequence** of `nums`.

 **Note:** Here, `abs(x - y)` represents the absolute difference between `x` and `y`.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,4,6,10]

 **Output:** 3

 **Explanation:** 

- One of the longest good subsequences of `nums` is `[1, 4, 6]`.
- The absolute differences between adjacent elements are `abs(4 - 1) = 3` and `abs(6 - 4) = 2`. Both 3 and 2 are prime numbers.
- Thus, the answer is 3.

 **Example 2:** 

 **Input:** nums = [1,4,10,9,6]

 **Output:** 4

 **Explanation:** 

- One of the longest good subsequences of `nums` is `[1, 4, 9, 6]`.
- The absolute differences between adjacent elements are `abs(4 - 1) = 3`, `abs(9 - 4) = 5` and `abs(6 - 9) = 3`. All of them are prime numbers.
- Thus, the answer is 4.

 

 **Constraints:** 

- `2 <= nums.length <= 1000`
- `1 <= nums[i] <= 107`

## Solution

**Language:** Java  
**Runtime:** 1425 ms (beats 11.86%)  
**Memory:** 46.2 MB (beats 92.94%)  
**Submitted:** 2026-12-21T14:26:04.196Z  

```java
import java.math.BigInteger;
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int [] zan=nums;
        int len=zan.length,best=1,max=0;;
        for(int v:zan) if(v>max) max=v;
        BitSet comp=new BitSet(max+1);
        for(int i=2;i*i<=max;i++){
            if(!comp.get(i)){
                for(int j=i*i;j<=max;j+=i) comp.set(j);
            }
        }
        int [] mem=new int[len];
        Arrays.fill(mem,1);
        for(int curr=1;curr<len;curr++){
            for(int prev=0;prev<curr;prev++){
                int diff=Math.abs(zan[curr]-zan[prev]);
                if(diff>1 && !comp.get(diff)){
                    mem[curr]=Math.max(mem[curr],mem[prev]+1);
                }
            }
            best=Math.max(best,mem[curr]);
        }
        return best;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-subsequence-with-prime-differences-ii/)