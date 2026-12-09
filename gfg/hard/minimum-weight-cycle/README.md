# Minimum Weight Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected and weighted graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

Find the minimum weight cycle in the graph and return its total weight.

 **Note:** The graph is guaranteed to contain at least one cycle.

 **Examples:** 

```
Input: adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]

Output: 6
Explanation: 

Minimum-weighted cycle is  0 -> 1 -> 4 -> 0 with a total weight of 6(2 + 1 + 3).
```

```
Input: adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]

Output: 5
Explanation: 

Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T05:09:31.393Z  

```java

import java.util.*;

class Solution {

  public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

    int V = adj.size();
    int ans = Integer.MAX_VALUE;

    for (int u = 0; u < V; u++) {

      for (ArrayList<Integer> edge : adj.get(u)) {

        int v = edge.get(0);
        int w = edge.get(1);

        // Process each undirected edge once
        if (u < v) {

          int path = dijkstra(adj, V, u, v, u, v, w);

          if (path != Integer.MAX_VALUE) {
            ans = Math.min(ans, path + w);
          }
        }
      }
    }

    return ans;
  }

  private int dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int V,
                       int src, int dst, int skipU, int skipV, int skipW) {

    int[] dist = new int[V];
    Arrays.fill(dist, Integer.MAX_VALUE);

    PriorityQueue<int[]> pq =
        new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

    dist[src] = 0;
    pq.add(new int[] {src, 0});

    while (!pq.isEmpty()) {

      int[] curr = pq.poll();

      int node = curr[0];
      int cost = curr[1];

      if (cost != dist[node]) {
        continue;
      }

      if (node == dst) {
        return cost;
      }

      for (ArrayList<Integer> edge : adj.get(node)) {

        int next = edge.get(0);
        int weight = edge.get(1);

        // Skip the selected undirected edge
        if ((node == skipU && next == skipV ||
             node == skipV && next == skipU) &&
            weight == skipW) {
          continue;
        }

        if (dist[node] != Integer.MAX_VALUE &&
            dist[node] + weight < dist[next]) {

          dist[next] = dist[node] + weight;
          pq.add(new int[] {next, dist[next]});
        }
      }
    }

    return Integer.MAX_VALUE;
  }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-weight-cycle/1)