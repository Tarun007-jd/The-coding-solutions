# Reversing the columns of a Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a matrix  **mat[][]**, reverse the order of its columns in-place so that the last column becomes the first, the second-last becomes the second, and so on.

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3], [5, 6, 7], [11, 10, 9], [13, 14, 15]]
Output: [[3, 2, 1], [7, 6, 5], [9, 10, 11], [15, 14, 13]]
Explanation: Array after exchanging columns: [[3, 2, 1], [7, 6, 5], [9, 10, 11], [15, 14, 13]]
```

```
Input: mat[][] = [[1, 2, 3, 4, 5], [6, 7, 8, 9, 10]]
Output: [[5, 4, 3, 2, 1], [10, 9, 8, 7, 6]]
Explanation: After reversing the column of matrix: [[5, 4, 3, 2, 1], [10, 9, 8, 7, 6]]
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T09:12:04.274Z  

```java
class Solution {
    // Function to reverse the columns of a matrix.
    static void reverseCol(int mat[][]) {
        // code here
        int r=mat.length;
        int c=mat[0].length;
        for(int i=0;i<r;i++){
            int left=0;
            int right=c-1;
            while(left<right){
                int temp=mat[i][left];
                mat[i][left]=mat[i][right];
                mat[i][right]=temp;
                left++;right--;
            }
        }
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reversing-the-columns-of-a-matrix-1587115621/1)