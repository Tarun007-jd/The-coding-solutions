# Ancestor Nodes in DAG

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V**  vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly reachable from vertex u.

Return a 2D array containing all ancestors of each vertex, sorted in ascending order.

A vertex u is considered an ancestor of vertex v if there exists a directed path from u to v in the graph.

 **Examples:** 

```
Input: adj[][] = [[4], [2], [], [], [1, 3]]

Output: [[], [0, 4], [0, 1, 4], [0, 4], [0]]
Explanation: 
There is no ancestor of 0.
Ancestors of 1 are 0, 4.
Ancestors of 2 are 0, 1, 4.
Ancestors of 3 are 0, 4.
Ancestors of 4 is 0.

```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: [[], [0], [0, 1], [0, 1, 2]]
Explanation:
There is no ancestor of 0.
Ancestors of 1 is 0.
Ancestors of 2 are 0, 1.
Ancestors of 3 are 0, 1, 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:42:09.203Z  

```java

class Solution {

    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] indegree = new int[V];

        boolean[][] ancestor = new boolean[V][V];

        // Step 1: Calculate indegree
        for (int u = 0; u < V; u++) {

            for (int v : adj.get(u)) {
                indegree[v]++;
            }
        }

        // Step 2: Add vertices with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {

            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 3: Process vertices in topological order
        while (!q.isEmpty()) {

            int u = q.poll();

            for (int v : adj.get(u)) {

                // u is a direct ancestor of v
                ancestor[u][v] = true;

                // All ancestors of u are also ancestors of v
                for (int i = 0; i < V; i++) {

                    if (ancestor[i][u]) {
                        ancestor[i][v] = true;
                    }
                }

                indegree[v]--;

                if (indegree[v] == 0) {
                    q.add(v);
                }
            }
        }

        // Step 4: Build answer in ascending order
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int v = 0; v < V; v++) {

            ArrayList<Integer> list = new ArrayList<>();

            for (int u = 0; u < V; u++) {

                if (ancestor[u][v]) {
                    list.add(u);
                }
            }

            result.add(list);
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1)