# Undirected Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with   V   vertices numbered from   0   to   V - 1 , represented by an adjacency list   adj[][] , where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.

Return true if the graph contains a cycle; otherwise, return false.

  Note:   The graph may consist of multiple connected components.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]]
Output: true
Explanation: 

1 -> 2 -> 0 -> 1 is a cycle.

```

```
Input: adj[][] = [[1], [0, 2], [1, 3], [2]]
Output: false
Explanation: 

No cycle in the graph.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T17:07:06.069Z  

```java

import java.util.*;

class Solution {

    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                Queue<int[]> q = new LinkedList<>();

                q.add(new int[]{i, -1});

                visited[i] = true;

                while (!q.isEmpty()) {

                    int[] curr = q.poll();

                    int node = curr[0];
                    int parent = curr[1];

                    for (int neighbour : adj.get(node)) {

                        if (!visited[neighbour]) {

                            visited[neighbour] = true;

                            q.add(new int[]{neighbour, node});
                        }

                        else if (neighbour != parent) {

                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)