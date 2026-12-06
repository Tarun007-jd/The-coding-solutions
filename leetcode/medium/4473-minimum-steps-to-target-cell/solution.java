
class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;

        int dist[][] = new int[m][n];
        int q[] = new int[m * n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(dist[i], -1);
        }

        int dr[] = {-1, 0, 1, 0};
        int dc[] = {0, 1, 0, -1};
        int bits[] = {1, 2, 4, 8};

        int front = 0;
        int rear = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int d = 0; d < 4; d++) {
                    int nr = i + dr[d];
                    int nc = j + dc[d];

                    if ((nr < 0 || nr >= m || nc < 0 || nc >= n)
                        && (grid[i][j] & bits[d]) != 0) {

                        if (dist[i][j] == -1) {
                            dist[i][j] = 1;
                            q[rear++] = i * n + j;
                        }
                    }
                }
            }
        }

        while (front < rear) {
            int curr = q[front++];

            int r = curr / n;
            int c = curr % n;

            if (r == target[0] && c == target[1]) {
                return dist[r][c];
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n
                    && (grid[r][c] & bits[d]) != 0
                    && dist[nr][nc] == -1) {

                    dist[nr][nc] = dist[r][c] + 1;
                    q[rear++] = nr * n + nc;
                }
            }
        }

        return -1;
    }
}
