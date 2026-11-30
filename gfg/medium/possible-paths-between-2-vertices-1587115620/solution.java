
import java.util.*;

class Solution {

    static final int MOD = 1000000007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj,
                          int u, int v) {

        int n = adj.size();

        int[] indegree = new int[n];

        long[] dp = new long[n];

        Queue<Integer> q = new LinkedList<>();

        // Calculate indegree
        for (int i = 0; i < n; i++) {

            for (int neighbour : adj.get(i)) {
                indegree[neighbour]++;
            }
        }

        // Add vertices with indegree 0
        for (int i = 0; i < n; i++) {

            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // One way to start at u
        dp[u] = 1;

        // Topological sorting + DP
        while (!q.isEmpty()) {

            int node = q.poll();

            for (int neighbour : adj.get(node)) {

                dp[neighbour] =
                    (dp[neighbour] + dp[node]) % MOD;

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        return (int) dp[v];
    }
}
