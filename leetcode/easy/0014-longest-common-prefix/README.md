# Longest Common Prefix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

 

Original
Java
 **Example 1:** 

```
Input: strs = ["flower","flow","flight"]
Output: "fl"

```

 **Example 2:** 

```
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.

```

 

 **Constraints:** 

- 1 <= strs.length <= 200
- 0 <= strs[i].length <= 200
- strs[i] consists of only lowercase English letters if it is non-empty.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 60.96%)  
**Memory:** 42.8 MB (beats 40.86%)  
**Submitted:** 2026-12-07T08:49:19.193Z  

```java
class Solution {
    public String longestCommonPrefix(String[] str) {
         Arrays.sort(str);
         String str1=str[0];
         String str2=str[str.length-1];
         int index=0;
         while(index < str1.length()){
            if(str1.charAt(index)==str2.charAt(index)){
                index++;
            }
            else{
                break;
            }
         }
         return str1.substring(0, index);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-common-prefix/)