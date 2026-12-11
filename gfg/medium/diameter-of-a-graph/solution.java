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