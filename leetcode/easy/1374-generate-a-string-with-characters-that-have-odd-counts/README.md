# Generate a String With Characters That Have Odd Counts

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `n`, *return a string with `n` characters such that each character in such string occurs **an odd number of times***.

The returned string must contain only lowercase English letters. If there are multiples valid strings, return **any** of them.  

 

Original
Java
 **Example 1:** 

```
Input: n = 4
Output: "pppz"
Explanation: "pppz" is a valid string since the character 'p' occurs three times and the character 'z' occurs once. Note that there are many other valid strings such as "ohhh" and "love".

```

 **Example 2:** 

```
Input: n = 2
Output: "xy"
Explanation: "xy" is a valid string since the characters 'x' and 'y' occur once. Note that there are many other valid strings such as "ag" and "ur".

```

 **Example 3:** 

```
Input: n = 7
Output: "holasss"

```

 

 **Constraints:** 

- `1 <= n <= 500`

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 19.95%)  
**Memory:** 45.7 MB (beats 12.02%)  
**Submitted:** 2026-12-15T15:58:34.921Z  

```java
class Solution {
    public String generateTheString(int n) {
        String ans="";
        if(n==1){
            return "a";
        }
        if(n%2==0){
        for(int i=0;i<n-1;i++){
            ans+="a";
        }
        if(ans.length()<n){
            ans+="b";
        }}
        else{
            ans+="a";
            for(int i=0;i<n-2;i++){
                ans+="b";
            }
            ans+="c";
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/)