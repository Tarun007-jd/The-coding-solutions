# Target Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `target`.

You want to build an **expression** out of nums by adding one of the symbols `'+'` and `'-'` before each integer in nums and then concatenate all the integers.

- For example, if `nums = [2, 1]`, you can add a `'+'` before `2` and a `'-'` before `1` and concatenate them to build the expression `"+2-1"`.

Return the number of different **expressions** that you can build, which evaluates to `target`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1,1,1], target = 3
Output: 5
Explanation: There are 5 ways to assign symbols to make the sum of nums be target 3.
-1 + 1 + 1 + 1 + 1 = 3
+1 - 1 + 1 + 1 + 1 = 3
+1 + 1 - 1 + 1 + 1 = 3
+1 + 1 + 1 - 1 + 1 = 3
+1 + 1 + 1 + 1 - 1 = 3

```

 **Example 2:** 

```
Input: nums = [1], target = 1
Output: 1

```

 

 **Constraints:** 

- `1 <= nums.length <= 20`
- `0 <= nums[i] <= 1000`
- `0 <= sum(nums[i]) <= 1000`
- `-1000 <= target <= 1000`

## Solution

**Language:** Java  
**Runtime:** 628 ms (beats 19.90%)  
**Memory:** 42.6 MB (beats 73.46%)  
**Submitted:** 2026-12-15T15:43:40.238Z  

```java
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return backtrack(nums,0,0,target);
    }
    private int backtrack(int[] nums,int index,int currentSum,int target){
        if(index==nums.length){
            if(currentSum==target){
                return 1;
            }
            return 0;
        }
        int add=backtrack(nums,index+1,currentSum+nums[index],target);
        int sub=backtrack(nums,index+1,currentSum-nums[index],target);
        return add+sub;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/target-sum/)