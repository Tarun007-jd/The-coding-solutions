
class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        int[] color = new int[n];
        Arrays.fill(color, -1);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (color[i] == -1) {

                color[i] = 0;
                q.add(i);

                while (!q.isEmpty()) {

                    int node = q.poll();

                    for (int neighbour : adj.get(node)) {

                        // If neighbour is not colored
                        if (color[neighbour] == -1) {

                            color[neighbour] = 1 - color[node];
                            q.add(neighbour);
                        }

                        // If both have the same color
                        else if (color[neighbour] == color[node]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}
