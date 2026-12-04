# Longest Word

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array arr[] containing strings of names. Your task is to return the longest string. If there are multiple names of the longest size, return the  **first**  occurring name.

 **Examples :** 

```
Input: arr[] = ["Geek", "Geeks", "Geeksfor", "GeeksforGeek", "GeeksforGeeks"]
Output: "GeeksforGeeks"
Explanation: Name "GeeksforGeeks" has maximum length among all names. 

```

```
Input: arr[] = ["Apple", "Mango", "Orange", "Banana"]
Output: "Orange"
Explanation: Names "Orange" and "Banana" both have maximum length among all names but Orange comes first so answer will be "Orange". 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T04:47:40.246Z  

```java
class Solution {
    public String longest(String[] arr) {
        // code here
        String max="";
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            if(str.length()>max.length()){
                max=str;
            }
        }
        return max;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/display-longest-name0853/1)