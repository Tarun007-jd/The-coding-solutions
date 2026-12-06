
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
