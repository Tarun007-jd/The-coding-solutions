import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitStep = new int[n];
        int maxCycle = -1;
        int step = 1;

        for (int start = 0; start < n; start++) {
            if (visitStep[start] != 0) continue;

            int entryStep = step;
            int node = start;

            while (node != -1 && visitStep[node] == 0) {
                visitStep[node] = step++;
                node = adj.get(node).isEmpty() ? -1 : adj.get(node).get(0);
            }

            if (node != -1 && visitStep[node] >= entryStep) {
                maxCycle = Math.max(maxCycle, step - visitStep[node]);
            }
        }

        return maxCycle;
    }
}