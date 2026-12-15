import java.util.*;

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        if (x == 0) return 0;

        int v = adj.size();
        boolean[] visited = new boolean[v];
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            level++;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                for (int next : adj.get(curr)) {
                    if (next == x) return level;
                    if (!visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }
        }

        return -1;
    }
}