# Minimum Height Roots

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with tree characteristics, consisting of  **V**  vertices numbered from  **0**  to **V-1**, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices connected to vertex u.

Any vertex can be chosen as the root of the tree. Find all the vertices that, when chosen as the root, result in the minimum possible height of the tree.

 **Note:**  The height of a rooted tree is defined as the maximum number of edges on the path from the root to any leaf node. Return the resulting vertices in any order.

 **Examples:** 

```
Input: adj[][] = [[2], [2], [0, 1, 3], [2, 4], [3]]
   
Output: [2, 3]
Explanation: If we choose vertices 2 or 3 as the root, the resulting tree has the minimum possible height, which is 2.
  

```

```
Input: adj[][] = [[1, 2, 3], [0], [0], [0]]
   
Output: [0]
Explanation: Only vertex 0 as root gives the minimum possible height, which is 1.
  
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T02:33:29.564Z  

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<Integer> result = new ArrayList<>();

        // Base case: 1 or 2 vertices are all minimum height roots
        if (v <= 2) {
            for (int i = 0; i < v; i++) {
                result.add(i);
            }
            return result;
        }

        int[] degree = new int[v];
        Queue<Integer> leaves = new ArrayDeque<>();

        for (int i = 0; i < v; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                leaves.offer(i);
            }
        }

        int remaining = v;
        while (remaining > 2) {
            int layerSize = leaves.size();
            remaining -= layerSize;

            for (int i = 0; i < layerSize; i++) {
                int leaf = leaves.poll();
                for (int neighbor : adj.get(leaf)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        leaves.offer(neighbor);
                    }
                }
            }
        }

        while (!leaves.isEmpty()) {
            result.add(leaves.poll());
        }

        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-height-roots/1)