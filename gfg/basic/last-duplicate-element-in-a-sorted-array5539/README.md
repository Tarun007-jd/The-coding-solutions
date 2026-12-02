# Last Duplicate in Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a sorted array  **arr[]** that may contain duplicate elements. Your task is to find the index of the last occurrence of any duplicate element and return the  **index**  along with the  **value**  of that element. If no duplicate element is found, return  **[-1, -1]**.

 **Examples :** 

```
Input: arr[] = [1, 5, 5, 6, 6, 7]
Output: [4, 6]
Explanation: Last duplicate element is 6 having index 4.
```

```
Input: arr[] = [1, 2, 3, 4, 5]
Output: [-1, -1]
Explanation: No duplicate elements are present in the array.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T09:30:12.846Z  

```java
class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        int index=-1;
        int val=-1;
        for(int i=arr.length-1;i>0;i--){
            
                if(arr[i]==arr[i-1]){
                    index=i;
                    val=arr[i];
                    break;
                }
            }
        int ans[]={index,val};
        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/last-duplicate-element-in-a-sorted-array5539/1)