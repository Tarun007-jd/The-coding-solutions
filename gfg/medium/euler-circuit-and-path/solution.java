import java.util.*;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        int start = -1;

        for (int i = 0; i < v; i++) {
            if (!adj.get(i).isEmpty()) {
                start = i;
                break;
            }
        }

        // If there are no edges at all, it trivially has an Eulerian Circuit
        if (start == -1) return 2;

        // Check that all non-isolated vertices are connected
        boolean[] visited = new boolean[v];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int curr = stack.pop();
            for (int next : adj.get(curr)) {
                if (!visited[next]) {
                    visited[next] = true;
                    stack.push(next);
                }
            }
        }

        int oddDegreeCount = 0;
        for (int i = 0; i < v; i++) {
            int deg = adj.get(i).size();
            if (deg > 0 && !visited[i]) {
                return 0;
            }
            if (deg % 2 != 0) {
                oddDegreeCount++;
            }
        }

        if (oddDegreeCount == 0) return 2;
        if (oddDegreeCount == 2) return 1;
        return 0;
    }
}