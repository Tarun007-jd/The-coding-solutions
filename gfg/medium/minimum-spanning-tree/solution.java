class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> a[1] - b[1]);

        pq.add(new int[]{0, 0});

        int sum = 0;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int weight = curr[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;

            sum += weight;

            for (ArrayList<Integer> neighbor : adj.get(node)) {

                int adjNode = neighbor.get(0);
                int edgeWeight = neighbor.get(1);

                if (!visited[adjNode]) {
                    pq.add(new int[]{adjNode, edgeWeight});
                }
            }
        }

        return sum;
    }
}