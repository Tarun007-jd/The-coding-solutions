
class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int V = adj.size();

        int[] color = new int[V];

        return solve(0, adj, m, color);
    }

    boolean solve(int node, ArrayList<ArrayList<Integer>> adj,
                  int m, int[] color) {

        // All vertices are successfully colored
        if (node == adj.size()) {
            return true;
        }

        // Try all available colors
        for (int c = 1; c <= m; c++) {

            boolean safe = true;

            // Check adjacent vertices
            for (int neighbour : adj.get(node)) {

                if (color[neighbour] == c) {
                    safe = false;
                    break;
                }
            }

            // Assign color if safe
            if (safe) {

                color[node] = c;

                // Move to the next vertex
                if (solve(node + 1, adj, m, color)) {
                    return true;
                }

                // Backtracking
                color[node] = 0;
            }
        }

        return false;
    }
}
