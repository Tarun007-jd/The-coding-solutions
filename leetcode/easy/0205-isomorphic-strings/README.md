# Isomorphic Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`,  *determine if they are isomorphic*.

Two strings `s` and `t` are isomorphic if the characters in `s` can be replaced to get `t`.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "egg", t = "add"

 **Output:**  true

 **Explanation:** 

The strings `s` and `t` can be made identical by:

- Mapping 'e' to 'a'.
- Mapping 'g' to 'd'.

 **Example 2:** 

 **Input:**  s = "f11", t = "b23"

 **Output:**  false

 **Explanation:** 

The strings `s` and `t` can not be made identical as `'1'` needs to be mapped to both `'2'` and `'3'`.

 **Example 3:** 

 **Input:**  s = "paper", t = "title"

 **Output:**  true

 

 **Constraints:** 

- 1 <= s.length <= 5 * 104
- t.length == s.length
- s and t consist of any valid ascii character.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 88.56%)  
**Memory:** 42.4 MB (beats 99.79%)  
**Submitted:** 2026-12-09T08:58:14.678Z  

```java
class Solution {
    public boolean isIsomorphic(String s, String t) {
       char[] map1=new char[256]; 
       char[] map2=new char[256];
       for(int i=0;i<s.length();i++){
        char ch1=s.charAt(i);
        char ch2=t.charAt(i);
        if(map1[ch1]!=0 && map1[ch1]!=ch2){
            return false;
        }
        if(map2[ch2]!=0 && map2[ch2]!=ch1){
            return false;
        }
        map1[ch1]=ch2;
        map2[ch2]=ch1;
       }
       return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/isomorphic-strings/)