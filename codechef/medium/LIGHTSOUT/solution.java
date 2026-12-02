import java.util.*;
import java.io.*;

class Codechef
{
	static DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

	static int ni() throws IOException {
		int r = 0, b = in.read();
		while (b < '0') b = in.read();
		while (b >= '0') {
			r = r * 10 + b - '0';
			b = in.read();
		}
		return r;
	}

	static void bfs(int s, int n, int[] start, int[] adj, int[] dist, int[] q) {
		Arrays.fill(dist, 0, n + 1, -1);
		int h = 0, t = 0;
		q[t++] = s;
		dist[s] = 0;
		while (h < t) {
			int u = q[h++];
			for (int e = start[u]; e < start[u + 1]; e++) {
				int v = adj[e];
				if (dist[v] < 0) {
					dist[v] = dist[u] + 1;
					q[t++] = v;
				}
			}
		}
	}

	public static void main (String[] args) throws java.lang.Exception
	{
		int T = ni();
		StringBuilder sb = new StringBuilder();
		while (T-- > 0) {
			int n = ni(), A = ni(), B = ni();
			int[] eu = new int[n - 1], ev = new int[n - 1];
			int[] start = new int[n + 2];
			for (int i = 0; i < n - 1; i++) {
				eu[i] = ni();
				ev[i] = ni();
				start[eu[i] + 1]++;
				start[ev[i] + 1]++;
			}
			int[] deg = new int[n + 1];
			for (int v = 1; v <= n; v++) deg[v] = start[v + 1];
			for (int v = 1; v <= n + 1; v++) start[v] += start[v - 1];
			int[] pos = new int[n + 2];
			for (int v = 0; v <= n + 1; v++) pos[v] = start[v];
			int[] adj = new int[2 * (n - 1)];
			for (int i = 0; i < n - 1; i++) {
				adj[pos[eu[i]]++] = ev[i];
				adj[pos[ev[i]]++] = eu[i];
			}
			int[] da = new int[n + 1], db = new int[n + 1], q = new int[n + 1];
			bfs(A, n, start, adj, da, q);
			bfs(B, n, start, adj, db, q);
			int best = Integer.MAX_VALUE;
			for (int v = 1; v <= n; v++) {
				if (deg[v] >= 3) {
					int val = 2 * Math.max(da[v], db[v]) + 1 + (da[v] == db[v] ? 1 : 0);
					if (val < best) best = val;
				}
			}
			sb.append(best == Integer.MAX_VALUE ? -1 : best).append('\n');
		}
		System.out.print(sb);
	}
}