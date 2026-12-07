# Reverse Words in a String III

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

 

Original
Java
 **Example 1:** 

```
Input: s = "Let's take LeetCode contest"
Output: "s'teL ekat edoCteeL tsetnoc"

```

 **Example 2:** 

```
Input: s = "Mr Ding"
Output: "rM gniD"

```

 

 **Constraints:** 

- 1 <= s.length <= 5 * 104
- s contains printable ASCII characters.
- s does not contain any leading or trailing spaces.
- There is at least one word in s.
- All the words in s are separated by a single space.

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 24.99%)  
**Memory:** 46 MB (beats 82.79%)  
**Submitted:** 2026-12-07T04:17:07.350Z  

```java
class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String [] words=s.split(" +");
        StringBuilder res=new StringBuilder();
        for(String word : words){
            res.append(new StringBuilder(word).reverse()).append(" ");
        }
        return res.toString().trim();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-words-in-a-string-iii/)