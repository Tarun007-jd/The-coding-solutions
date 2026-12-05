
class Solution {

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        ArrayList<Integer> order = new ArrayList<>();

        // STEP 1: DFS and store finishing order
        int[] nextIndex = new int[V];

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                ArrayDeque<Integer> stack = new ArrayDeque<>();

                stack.push(i);
                visited[i] = true;

                while (!stack.isEmpty()) {

                    int node = stack.peek();

                    if (nextIndex[node] < adj.get(node).size()) {

                        int neighbour =
                            adj.get(node).get(nextIndex[node]++);

                        if (!visited[neighbour]) {
                            visited[neighbour] = true;
                            stack.push(neighbour);
                        }

                    } else {

                        // All neighbours processed
                        order.add(stack.pop());
                    }
                }
            }
        }

        // STEP 2: Create transpose graph
        ArrayList<ArrayList<Integer>> transpose =
            new ArrayList<>();

        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {

            for (int neighbour : adj.get(i)) {

                transpose.get(neighbour).add(i);
            }
        }

        // STEP 3: DFS on transpose in reverse finishing order
        Arrays.fill(visited, false);

        int count = 0;

        for (int i = V - 1; i >= 0; i--) {

            int node = order.get(i);

            if (!visited[node]) {

                count++;

                ArrayDeque<Integer> stack = new ArrayDeque<>();

                stack.push(node);
                visited[node] = true;

                while (!stack.isEmpty()) {

                    int curr = stack.pop();

                    for (int neighbour : transpose.get(curr)) {

                        if (!visited[neighbour]) {

                            visited[neighbour] = true;
                            stack.push(neighbour);
                        }
                    }
                }
            }
        }

        return count;
    }
}
