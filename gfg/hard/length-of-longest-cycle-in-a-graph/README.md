# Longest Cycle in Special Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed special graph where each vertex has at most one outgoing edge, find the length of the longest cycle in the graph.  The graph is given as adjacency list  **adj[][]**.

Return -1 if the graph contains no cycle.

 **Examples:** 

```
Input: adj[][] = [[5], [0], [4], [1], [6], [6], [3]]

Output: 5
Explanation: The longest cycle in the graph is: 0 -> 5 -> 6 -> 3 -> 1 -> 0.The cycle contains 5 distinct vertices, so its length is 5.
```

```
Input: adj[][] = [[1], [2], [3], [0], [1], [4], [2], [6]]

Output: 4
Explanation: The longest cycle in the graph is: 0 -> 1 -> 2 -> 3 -> 0. Therefore, the longest cycle has length 4.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:17:49.266Z  

```java
import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitStep = new int[n];
        int maxCycle = -1;
        int step = 1;

        for (int start = 0; start < n; start++) {
            if (visitStep[start] != 0) continue;

            int entryStep = step;
            int node = start;

            while (node != -1 && visitStep[node] == 0) {
                visitStep[node] = step++;
                node = adj.get(node).isEmpty() ? -1 : adj.get(node).get(0);
            }

            if (node != -1 && visitStep[node] >= entryStep) {
                maxCycle = Math.max(maxCycle, step - visitStep[node]);
            }
        }

        return maxCycle;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1)