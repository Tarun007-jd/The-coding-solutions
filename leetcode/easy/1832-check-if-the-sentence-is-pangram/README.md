# Check if the Sentence Is Pangram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A  **pangram**  is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return `true` *if* `sentence` *is a  **pangram**, or* `false` *otherwise.* 

 

Original
Java
 **Example 1:** 

```
Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains at least one of every letter of the English alphabet.

```

 **Example 2:** 

```
Input: sentence = "leetcode"
Output: false

```

 

 **Constraints:** 

- 1 <= sentence.length <= 1000
- sentence consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 21.21%)  
**Memory:** 43.2 MB (beats 7.88%)  
**Submitted:** 2026-12-07T08:13:04.609Z  

```java
class Solution {
    public boolean checkIfPangram(String s) {
        if(s.length()<26){
            return false;
        }
        var al=new ArrayList<Character>();
        for(char c: s.toCharArray()){
            al.add(c);
        }
        for(char a='a';a<='z';a++){
            if(!al.contains(a)){
                return false;
            }
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)