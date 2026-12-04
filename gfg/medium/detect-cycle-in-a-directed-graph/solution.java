
class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] indegree = new int[V];

        // Step 1: Calculate indegree of every vertex
        for (int i = 0; i < V; i++) {
            for (int neighbour : adj.get(i)) {
                indegree[neighbour]++;
            }
        }

        // Step 2: Add vertices with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 3: Process vertices using BFS
        int count = 0;

        while (!q.isEmpty()) {

            int node = q.poll();
            count++;

            for (int neighbour : adj.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        // Step 4: Check whether all vertices were processed
        return count != V;
    }
}
