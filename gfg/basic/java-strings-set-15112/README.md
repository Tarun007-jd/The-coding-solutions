# Concatenate and Reverse

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two strings  **s1**  and  **s2**, join s1 and s2 into one string, reverse it, and return the reversed string.

 **Examples:** 

```
Input: s1 = "Geeks", s2 = "forGeeks"
Output: "skeeGrofskeeG" 
Explanation: Joining s1 and s2 to get "GeeksforGeeks" then reversing it to "skeeGrofskeeG".

```

```
Input: s1 = "Practice", s2 = "Geeks"
Output: "skeeGecitcarP"
Explanation: Joining s1 and s2 to get "PracticeGeeks" then reversing it to"skeeGecitcarP".
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:08:20.651Z  

```java
class Solution {
    public String concatReverse(String s1, String s2) {
        // code here
        String s3=s1+s2;
        StringBuilder ans=new StringBuilder();
        for(int i=s3.length()-1;i>=0;i--){
            ans.append(s3.charAt(i));
        }
        return ans.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-strings-set-15112/1)