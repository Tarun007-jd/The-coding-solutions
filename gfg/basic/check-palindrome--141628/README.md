# Check Palindrome Ignoring Case

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s** consisting only of English alphabets, check whether it is a palindrome or not, ignoring the case of the letters. A string is a palindrome if it reads the same forward and backward when case differences are ignored.

Return true if s is a palindrome, otherwise return false.

 **Examples:** 

```
Input: s = "Hello"
Output: false
Explanation: Hello is not equal to olleH so it's not a palindrome.
```

```
Input: s = "TenEt"
Output: true
Explanation: TenEt == tEneT as we are ignoring the case.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T09:58:14.134Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
        // code here
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equalsIgnoreCase(reversed);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-palindrome--141628/1)