# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "anagram", t = "nagaram"

 **Output:**  true

 **Example 2:** 

 **Input:**  s = "rat", t = "car"

 **Output:**  false

 

 **Constraints:** 

- 1 <= s.length, t.length <= 5 * 104
- s and t consist of lowercase English letters.

 

 **Follow up:**  What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 10 ms (beats 32.38%)  
**Memory:** 46 MB (beats 36.22%)  
**Submitted:** 2026-12-07T06:31:38.751Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        char[] n=new char[s.length()];
        for(int i=0;i<n.length;i++){
            n[i]=s.charAt(i);
        }
        char[] m=new char[t.length()];
        for(int i=0;i<m.length;i++){
            m[i]=t.charAt(i);
        }
        if(s.length()!=t.length()){
            return false;
        }
        Arrays.sort(n);
        Arrays.sort(m);
        for(int i=0;i<n.length;i++){
            if(n[i]!=m[i]){
                return false;
            }
        }
    return true;

        // int sum=0;
        // for(int i=0;i<s.length();i++){
        //     sum+=s.charAt(i);
        // }
        // for(int i=0;i<t.length();i++){
        //     sum-=t.charAt(i);
        // }
        // if(sum==0){
        //     return true;
        // }
        // else{
        //     return false;
        // }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)