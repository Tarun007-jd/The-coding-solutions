# Graph Diameter

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected connected graph with V vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly connected to vertex u.

Find the diameter of the graph. Diameter of a graph is the number of edges in the longest path between any two vertices in the graph.

 **Note:**  The graph does not contain any cycles.

 **Examples:** 

```
Input: adj[][] = [[1, 4], [0, 3, 2], [1, 5], [1], [0], [2]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 4 to vertices 5 (4 -> 0 -> 1 -> 2 -> 5).

```

```
Input: adj[][] = [[2, 4, 3], [3, 6], [0], [0, 1, 5], [0], [3], [1]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 2 to vertices 6 (2 -> 0 -> 3 -> 1 -> 6).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:01:50.095Z  

```java
import java.util.*;

class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        if (V <= 1) return 0;

        // First BFS: Find one endpoint (farthestNode) of the diameter
        int[] firstPass = bfs(0, V, adj);
        int farthestNode = firstPass[0];

        // Second BFS: Find the distance to the opposite endpoint from farthestNode
        int[] secondPass = bfs(farthestNode, V, adj);

        return secondPass[1];
    }

    // Helper BFS returning [farthestNode, maxDistance]
    private int[] bfs(int start, int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited[start] = true;

        int farthestNode = start;
        int distance = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                farthestNode = curr;

                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return new int[]{farthestNode, distance};
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/diameter-of-a-graph/1)