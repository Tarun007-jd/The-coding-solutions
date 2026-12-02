# LIGHTSOUT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lights Out

The lights on the spaceship are out! The ship has $N$ rooms connected by $N - 1$ corridors, so that every room can be reached from every other room.

Two crewmates are standing in different rooms: Crewmate 1 in room $A$ and Crewmate 2 in room $B$. They want to swap rooms, so Crewmate 1 must end up in room $B$ and Crewmate 2 in room $A$.

Every second, each crewmate either stays where they are or walks along one corridor to an adjacent room. Both crewmates choose independently, and both moves happen at the same time.

Since they can't see in the dark:

- they must never be in the same room at the end of a second, and
- they must never walk along the same corridor in opposite directions during the same second.

A crewmate may walk into the room that the other crewmate is leaving during that same second.

Find the minimum number of seconds the crewmates need to swap rooms, or report $-1$ if it is impossible.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of multiple lines of input. The first line of each test case contains three space-separated integers $N$, $A$ and $B$ — the number of rooms and the starting rooms of Crewmate 1 and Crewmate 2. The next $N - 1$ lines each contain two space-separated integers $u$ and $v$, denoting a corridor between rooms $u$ and $v$.
### Output Format

For each test case, output on a new line the minimum number of seconds needed for the crewmates to swap rooms, or $-1$ if it is impossible.

### Constraints
- $1 \leq T \leq 10^4$
- $2 \leq N \leq 2 \cdot 10^5$
- $1 \leq A, B \leq N$ and $A \neq B$
- $1 \leq u, v \leq N$
- Every room can be reached from every other room using the corridors.
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
4
3 1 3
1 2
2 3
4 2 3
1 2
1 3
4 1
7 1 6
1 2
2 3
3 4
4 5
5 6
2 7
6 4 1
1 4
1 2
2 3
2 5
6 2

```

```
-1
4
9
5

```

### Explanation:

 **Test case 1:**  It can be shown that the crewmates cannot swap rooms.

 **Test case 2:**  One optimal plan, listing the rooms of Crewmate 1 and Crewmate 2 at the end of each second:

- Second $1$: rooms $1$ and $3$.
- Second $2$: rooms $4$ and $1$.
- Second $3$: rooms $1$ and $2$.
- Second $4$: rooms $3$ and $2$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:48:06.250Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/LIGHTSOUT)