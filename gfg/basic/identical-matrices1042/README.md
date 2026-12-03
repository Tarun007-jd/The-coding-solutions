# Check Identical Matrices

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two square matrices  **mat1[][]** and  **mat2[][]**, determine whether the matrices are identical or not.

 **Examples:** 

```
Input: mat1[][] = [[1, 2], [3, 4]], mat2[][] = [[1, 2], [3, 4]]
Output: true
Explanation: Both the matrices are identical, so the answer is 1.
```

```
Input: mat1[][] = [[1, 2], [3, 4], mat2[][] = [[1, 2], [3, 2]]
Output: false
Explanation: Both the matrices are not identical, So, answer is 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T03:52:44.933Z  

```java
class Solution {
    public boolean identicalMat(int[][] mat1, int[][] mat2) {
        // code here
        boolean id=true;
        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat2.length;j++){
                if(mat1[i][j]!=mat2[i][j]){
                    id=false;
                    break;
                }
            }
        }
        return id;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/identical-matrices1042/1)