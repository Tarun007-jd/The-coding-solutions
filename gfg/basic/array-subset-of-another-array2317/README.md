# All of One Array in Another

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two arrays  **a[]**  and **b[]**, check whether every element of b[] is present in a[] with at least the same frequency.

Return true if all elements of b[] are present in a[] with the required frequency; otherwise, return false.

 **Examples:** 

```
Input: a[] = [11, 7, 1, 13, 21, 3, 7, 3], b[] = [11, 3, 7, 1, 7]
Output: true
Explanation: All elements of b[] are present in a[]. Element 7 appears twice in both arrays, while all other elements appear at least once in a[]. Hence, the output is true.
```

```
Input: a[] = [1, 2, 3, 4, 4, 5, 6], b[] = [1, 2, 4]
Output: true
Explanation: All elements of b[] are present in a[].
```

```
Input: a[] = [10, 5, 2, 23, 19], b[] = [19, 5, 3]
Output: false
Explanation: Element 3 is not present in a[].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T12:56:07.671Z  

```java

class Solution {
    public boolean isArrayPresent(int a[], int b[]) {
        // code here
        HashMap<Integer,Integer> hp=new HashMap<>();
        for(int i=0;i<a.length;i++){
            hp.put(a[i],hp.getOrDefault(a[i],0)+1);
        }
        for(int i=0;i<b.length;i++){
            int count=hp.getOrDefault(b[i],0);
            if(count==0){
                return false;
            }
            hp.put(b[i],count-1);
        }
        return true;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/array-subset-of-another-array2317/1)