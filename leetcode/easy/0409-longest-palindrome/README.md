# Longest Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` which consists of lowercase or uppercase letters, return the length of the  **longest palindrome**  that can be built with those letters.

Letters are  **case sensitive**, for example, `"Aa"` is not considered a palindrome.

 

Original
Java
 **Example 1:** 

```
Input: s = "abccccdd"
Output: 7
Explanation: One longest palindrome that can be built is "dccaccd", whose length is 7.

```

 **Example 2:** 

```
Input: s = "a"
Output: 1
Explanation: The longest palindrome that can be built is "a", whose length is 1.

```

 

 **Constraints:** 

- 1 <= s.length <= 2000
- s consists of lowercase and/or uppercase English letters only.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.85%)  
**Memory:** 42.5 MB (beats 81.66%)  
**Submitted:** 2026-12-09T09:38:27.721Z  

```java
class Solution {
    public int longestPalindrome(String s) {
        int arr[]=new int[126];
        for(char c:s.toCharArray()){
            arr[c]++;
        }
        int length=0;
        boolean hasOdd=false;
        for(int count:arr){
            if(count%2==0){
                length+=count;
            }
            else{
                length+=count-1;
                hasOdd=true;
            }
        }
        return hasOdd?length+1:length;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-palindrome/)