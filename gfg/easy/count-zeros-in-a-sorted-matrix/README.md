# Count Zeros in a Sorted Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary Square matrix  **mat[][],**  where each row and column of the matrix is sorted in ascending order. Find the total number of zeros present in the matrix.

 **Examples:** 

```
Input: mat[][] = [[0, 0, 0], [0, 0, 1], [0, 1, 1]]
 
Output: 6
Explanation: The first, second and third row contains 3, 2 and 1 zeroes respectively.
```

```
Input: mat[][] = [[1, 1], [1, 1]]
 
Output: 0
Explanation: There are no zeroes in any of the rows.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T04:54:27.120Z  

```java
class Solution {
    public int countZeros(int[][] mat) {
        // code here
        int c=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==0){
                    c++;
                }
            }
        }
        return c;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-zeros-in-a-sorted-matrix/1)