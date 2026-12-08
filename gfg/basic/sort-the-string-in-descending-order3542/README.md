# Sort String in Descending Order

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s** containing only lowercase alphabets, the task is to sort it in lexicographically descending order.

 **Examples:** 

```
Input: s = "geeks"
Output: "skgee"
Explanation: It's the lexicographically descending order.

```

```
Input: s = "for"
Output: "rof"
Explanation: "rof" is in lexicographically-descending order.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:40:16.242Z  

```java
class Solution {
    public String reverseSort(String s) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        return new StringBuilder(new String(arr)).reverse().toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-the-string-in-descending-order3542/1)