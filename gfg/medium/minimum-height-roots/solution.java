import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<Integer> result = new ArrayList<>();

        // Base case: 1 or 2 vertices are all minimum height roots
        if (v <= 2) {
            for (int i = 0; i < v; i++) {
                result.add(i);
            }
            return result;
        }

        int[] degree = new int[v];
        Queue<Integer> leaves = new ArrayDeque<>();

        for (int i = 0; i < v; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                leaves.offer(i);
            }
        }

        int remaining = v;
        while (remaining > 2) {
            int layerSize = leaves.size();
            remaining -= layerSize;

            for (int i = 0; i < layerSize; i++) {
                int leaf = leaves.poll();
                for (int neighbor : adj.get(leaf)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        leaves.offer(neighbor);
                    }
                }
            }
        }

        while (!leaves.isEmpty()) {
            result.add(leaves.poll());
        }

        return result;
    }
}