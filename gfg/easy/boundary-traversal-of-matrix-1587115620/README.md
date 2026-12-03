# Matrix Boundary Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a matrix  **mat[][]**. Return the boundary traversal on the matrix in a clockwise manner starting from the first row of the matrix.

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15,16]]
Output: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]
Explanation: The boundary traversal is: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]

```

```
Input:mat[][] = [[12, 11, 10, 9], [8, 7, 6, 5], [4, 3, 2, 1]]
Output: [12, 11, 10, 9, 5, 1, 2, 3, 4, 8]
Explanation: The boundary traversal is: [12, 11, 10, 9, 5, 1, 2, 3, 4, 8]
```

```
Input:mat[][] = [[12, 11], [4, 3]] 
Output: [12, 11, 3, 4]
Explanation: The boundary traversal is: [12, 11, 3, 4]

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T04:35:10.697Z  

```java
class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {

        ArrayList<Integer> al = new ArrayList<>();

        int r = mat.length;
        int c = mat[0].length;

        // Single row
        if (r == 1) {
            for (int j = 0; j < c; j++) {
                al.add(mat[0][j]);
            }
            return al;
        }

        // Single column
        if (c == 1) {
            for (int i = 0; i < r; i++) {
                al.add(mat[i][0]);
            }
            return al;
        }

        // 1. Top row: Left to Right
        for (int j = 0; j < c; j++) {
            al.add(mat[0][j]);
        }

        // 2. Right column: Top to Bottom
        for (int i = 1; i < r; i++) {
            al.add(mat[i][c - 1]);
        }

        // 3. Bottom row: Right to Left
        for (int j = c - 2; j >= 0; j--) {
            al.add(mat[r - 1][j]);
        }

        // 4. Left column: Bottom to Top
        for (int i = r - 2; i >= 1; i--) {
            al.add(mat[i][0]);
        }

        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/boundary-traversal-of-matrix-1587115620/1)