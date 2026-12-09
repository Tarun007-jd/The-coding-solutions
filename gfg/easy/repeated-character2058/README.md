# Repeated Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s** consisting of lowercase English letters, find the first character that repeats in the string.

 **Note:**  If the string contains no repeating characters, return '#'.

 **Examples :** 

```
Input: s = "geeksforgeeks"
Output: g
Explanation: g, e, k and s are the repeating characters. Out of these, g occurs first. 

```

```
Input: s = "abcde"
Output: '#'
Explanation: No repeating character present, so return '#'.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T06:57:56.094Z  

```java
class Solution {
    char firstRep(String s) {
        // code here
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(s.indexOf(ch)!=s.lastIndexOf(ch)){
                return ch;
            }
        }
        return '#';
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/repeated-character2058/1)