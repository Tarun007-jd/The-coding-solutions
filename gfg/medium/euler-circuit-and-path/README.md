# Euler Circuit and Path

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An Eulerian Path is a path in a graph that visits every edge exactly once. An Eulerian Circuit is an Eulerian Path that starts and ends at the same vertex.

Given an undirected graph represented by an adjacency list **adj[][]**, where adj[i] contains all vertices connected to vertex i by an edge, determine whether the graph contains an Eulerian Path or an Eulerian Circuit.

- Return 2 if the graph contains an Eulerian Circuit.
- Return 1 if the graph contains an Eulerian Path but not an Eulerian Circuit.
- Return 0 if the graph contains neither.

 **Examples** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1]]

Output: 2
Explanation: Following is an eulerian circuit in the mentioned graph: 1 -> 2 -> 0 -> 1
``` ```
Input: adj[][] = [[1, 2], [0], [0]]

Output: 1
Explanation: Following is an eulerian path in the mentioned graph: 1 -> 0 -> 2
```

## Solution

**Language:** Java  
**Runtime:** 0.92 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T04:30:45.464Z  

```java
import java.util.*;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        int start = -1;

        for (int i = 0; i < v; i++) {
            if (!adj.get(i).isEmpty()) {
                start = i;
                break;
            }
        }

        // If there are no edges at all, it trivially has an Eulerian Circuit
        if (start == -1) return 2;

        // Check that all non-isolated vertices are connected
        boolean[] visited = new boolean[v];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int curr = stack.pop();
            for (int next : adj.get(curr)) {
                if (!visited[next]) {
                    visited[next] = true;
                    stack.push(next);
                }
            }
        }

        int oddDegreeCount = 0;
        for (int i = 0; i < v; i++) {
            int deg = adj.get(i).size();
            if (deg > 0 && !visited[i]) {
                return 0;
            }
            if (deg % 2 != 0) {
                oddDegreeCount++;
            }
        }

        if (oddDegreeCount == 0) return 2;
        if (oddDegreeCount == 2) return 1;
        return 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/euler-circuit-and-path/1)