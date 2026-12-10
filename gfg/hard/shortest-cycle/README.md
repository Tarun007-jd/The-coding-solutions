# Shortest Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected graph with  **V**  vertices numbered from 0 to V-1, represented by a 2D adjacency list  **adj[][]**, where adj[i] contains all vertices adjacent to vertex i.

Find the length of the shortest cycle in the graph. If the graph does not contain any cycle, return -1.

 **Note:** A cycle is a path that starts and ends at the same vertex without repeating any edge or vertex (except the start/end vertex). The shortest cycle is the one with the minimum number of edges.

 **Examples:** 

```
Input: adj[][] = [[5, 6], [5, 6, 4], [6, 3], [2, 4], [3, 1], [0, 1], [0, 1, 2]]

Output: 4
Explanation: Possible cycles are: 
0 -> 5 -> 1 -> 6 -> 0 (length = 4)
1 -> 4 -> 3 -> 2 -> 6 -> 1 (length = 5)
The smallest one is 0 -> 5 -> 1 -> 6 -> 0, with length 4. 
```

```
Input: adj[][] = [[5, 6], [2, 4, 5, 6], [1, 6, 3], [2, 4], [1, 3], [0, 1], [0, 1, 2]]

Output: 3
Explanation: Possible cycles include:
1 -> 2 -> 6 -> 1 (length = 3)
1 -> 2 -> 3 -> 4 -> 1 (length = 4)
0 -> 5 -> 1 -> 6 -> 0 (length = 4)
The smallest one is 1 -> 2 -> 6 -> 1, with length 3.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T16:44:23.050Z  

```java
class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int best = Integer.MAX_VALUE;

        int[] dist = new int[n];
        int[] parent = new int[n];
        int[] queue = new int[n];

        for (int src = 0; src < n && best > 3; src++) {
            Arrays.fill(dist, -1);
            int head = 0, tail = 0;

            dist[src] = 0;
            parent[src] = -1;
            queue[tail++] = src;

            while (head < tail) {
                int u = queue[head++];

                // No shorter cycle can be found from this source anymore
                if (2 * dist[u] + 1 >= best) break;

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue[tail++] = v;
                    } else if (v != parent[u]) {
                        best = Math.min(best, dist[u] + dist[v] + 1);
                    }
                }
            }
        }

        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-cycle/1)