# Uncommon Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given two strings  **s1**  and  **s2**. Your task is to identify the characters that appear in either string but not in both (i.e., characters that are unique to one of the strings). Return the result as a sorted string.

 **Examples:** 

```
Input: s1 = "geeksforgeeks", s2 = "geeksquiz"
Output: "fioqruz"
Explanation: The characters 'f', 'i', 'o', 'q', 'r', 'u', and 'z' are present in either s1 or s2, but not in both.
```

```
Input: s1 = "characters", s2 = "alphabets"
Output: "bclpr"
Explanation: The characters 'b', 'c', 'l', 'p', and 'r' are present in either s1 or s2, but not in both.
```

```
Input: s1 = "rome", s2 = "more"
Output: ""
Explanation: Both strings contain the same characters, so there are no unique characters. The output is an empty string.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T06:54:34.340Z  

```java
class Solution {
    String uncommonChars(String s1, String s2) {
        boolean [] v1=new boolean[26];
        for(int i=0;i<s1.length();i++){
            v1[s1.charAt(i)-'a']=true;
        }
        boolean [] v2=new boolean[26];
        for(int i=0;i<s2.length();i++){
            v2[s2.charAt(i)-'a']=true;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<26;i++){
            if(v1[i]!=v2[i]){
                sb.append((char)('a'+i));
            }
        }
        return sb.toString(); 
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/uncommon-characters4932/1)