# Get Smaller in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[],**  return all the elements which are less than a given value **x**. The order of returned smaller elements should be according their appearance in the input array. 

 **Examples:** 

```
Input: arr[] = [54, 43, 2, 1, 5], x = 7
Output: 2 1 5
Explanation: 2, 1, 5 are smaller than 7.
```

```
Input: arr[] = [324, 5, 2, 2, 3], x = 3
Output: 2 2
Explanation: 2, 2 are smaller than 3.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T09:07:15.536Z  

```java
class Solution {
    public ArrayList<Integer> getSmaller(int arr[], int target) {
        // code here
        var al=new ArrayList<Integer>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<target){
                al.add(arr[i]);
            }
        }
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/get-smaller-elements/1)