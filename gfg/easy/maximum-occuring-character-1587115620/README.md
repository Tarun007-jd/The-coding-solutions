# Most Frequent Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**  of lowercase English letters, find the character that occurs the most. If more than one character has the maximum frequency, return the lexicographically smallest one.

 **Examples:** 

```
Input: s = "testsample"
Output: 'e'
Explanation: 'e' is the character which is having the highest frequency.
```

```
Input: s = "output"
Output: 't'
Explanation: 't' and 'u' are the characters with the same frequency, but 't' is lexicographically smaller.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T05:05:30.609Z  

```java
class Solution {
    public char maxOccurringChar(String s) {
        // code here
        int [] freq=new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            freq[c-'a']++;
        }
        int max=0;
        char maxChar=' ';
        for(int i=0;i<26;i++){
            if(freq[i]>max){
                max=freq[i];
                maxChar=(char)('a'+i);
            }
        }
        return maxChar;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-occuring-character-1587115620/1)