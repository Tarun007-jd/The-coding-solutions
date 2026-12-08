# Longest Palindromic Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, return  *the longest*   *palindromic*   *substring*  in `s`.

 

Original
Java
 **Example 1:** 

```
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

```

 **Example 2:** 

```
Input: s = "cbbd"
Output: "bb"

```

 

 **Constraints:** 

- 1 <= s.length <= 1000
- s consist of only digits and English letters.

## Solution

**Language:** Java  
**Runtime:** 20 ms (beats 37.29%)  
**Memory:** 46.2 MB (beats 29.33%)  
**Submitted:** 2026-12-08T05:09:40.208Z  

```java
class Solution {
    public static String expandAroundCenter(String s,int left,int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;right++;
        }
        return s.substring(left+1,right);
    }

    public String longestPalindrome(String s) {
        if(s.length()<=1) return s;
        String longest="";
        for(int i=0;i<s.length();i++){
            String odd=expandAroundCenter(s,i,i);   // for odd length palindrome the center is (center = i)
            String even=expandAroundCenter(s,i,i+1);  // for even length palindrome the ( center = i, i+1)
            if(odd.length()>longest.length())longest=odd; // update the longest
            if(even.length()>longest.length())longest=even;
        }
        return longest;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-palindromic-substring/)