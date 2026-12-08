# Count Uppercase Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, count the total number of uppercase English letters present in it.

 **Examples:** 

```
Input: s = "ckjkUUYII"
Output: 5
Explanation: The uppercase characters present in the string are 'U', 'U', 'Y', 'I', and 'I'.

```

```
Input: s = "abcd"
Output: 0
Explanation: There are no uppercase characters present in the string.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:31:22.960Z  

```java
class Solution {
    int countCamelCase(String s) {

        // code here
        int c=0;
        for(int i=0;i<s.length();i++){
            if(Character.isUpperCase(s.charAt(i))){
                c++;
            }
        }
        return c;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-camel3348/1)