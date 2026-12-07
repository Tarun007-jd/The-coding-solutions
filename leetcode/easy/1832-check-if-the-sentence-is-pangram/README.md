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
**Runtime:** 1 ms (beats 87.70%)  
**Memory:** 42.6 MB (beats 48.37%)  
**Submitted:** 2026-12-07T08:20:53.108Z  

```java
class Solution {
    public boolean checkIfPangram(String s) {
        boolean[] seen=new boolean[26];
        for(char c: s.toCharArray()){
            seen[c - 'a'] = true;
        }
        for(boolean b : seen){
            if(!b){
                return false;
            }
        }
        return true;
        
        
        // if(s.length()<26){
        //     return false;
        // }
        // var al=new ArrayList<Character>();
        // for(char c: s.toCharArray()){
        //     al.add(c);
        // }
        // for(char a='a';a<='z';a++){
        //     if(!al.contains(a)){
        //         return false;
        //     }
        // }
        // return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)