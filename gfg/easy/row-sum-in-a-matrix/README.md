# Row Sum in a Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2-D integer matrix  **mat[][]**. Return a list of integers where  **list[i]** represents the sum of elements of the  **ith** row of the matrix.

 **Note:** The sum of any row will remain within the range of an integer

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [6, 15, 24]
Explanation: Row 1 -> 1+2+3=6, Row 2 -> 4+5+6=15, Row 3 -> 7+8+9=24 
```

```
Input: mat[][] = [[1, 2], [10, 2], [3, 3]]
Output: [3, 12, 6]
Explanation: Row 1 -> 1+2=3, Row 2 -> 10+2=12, Row 3 -> 3+3=6 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T04:46:13.825Z  

```java
class Solution {
    public static int[] rowSum(int mat[][]) {
        // Code here
        int ans[]=new int[mat.length];
        for(int i=0;i<mat.length;i++){
            int sum=0;
            for(int j=0;j<mat[0].length;j++){
                sum=sum+mat[i][j];
            }
            ans[i]=sum;
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/row-sum-in-a-matrix/1)