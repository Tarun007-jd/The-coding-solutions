# Concatenate List of Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of lower case English characters as strings, merge all of them into a string. Note that the size of every string in the input array is 1 only.

 **Examples:** 

```
Input: arr[] = ["g", "e", "e", "k", "s", "f", "o", "r", "g", "e", "e", "k", "s"]
Output: geeksforgeeks
Explanation: combined all the characters to form a single string.

```

```
Input: arr[] = ["e", "e", "b", "a"]
Output: eeba
Explanation: combined all the characters to form a single string. 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:42:41.109Z  

```java
class Solution {
    public String charToStr(String[] arr) {
        // code here
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            ans.append(arr[i]);
        }
        return ans.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-a-list-of-characters-into-a-string5142/1)