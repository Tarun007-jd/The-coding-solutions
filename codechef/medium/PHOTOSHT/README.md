# PHOTOSHT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Photoshoot

$N$ students with heights $1, 2, \ldots, N$ are lining up in a row for their class photo.
The positions in the row are numbered $1$ to $N$ from left to right.

The photographer wants everyone to look centered: for  **every**  student, the number of taller students standing to their left and the number of taller students standing to their right must differ by  **at most $1$.** 

Some students are fussy and insist on standing at a particular position. This is described by an array $A$ of length $N$:

- if $A_i = 0$, nobody insists on standing at position $i$;
- if $A_i \gt 0$, the student with height $A_i$ insists on standing at position $i$.

Find an arrangement that satisfies the photographer and every fussy student, or report that none exists.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input. The first line of each test case contains a single integer $N$ — the number of students. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$.
### Output Format

For each test case, output on a new line:

- $-1$, if there is no valid arrangement;
- otherwise, $N$ space-separated integers — the heights of the students standing at positions $1, 2, \ldots, N$.

If there are multiple valid arrangements, you may output any of them.

### Constraints
- $1 \leq T \leq 10^4$
- $1 \leq N \leq 4 \cdot 10^5$
- $0 \leq A_i \leq N$
- All positive values $A_i$ are distinct.
- The sum of $N$ over all test cases does not exceed $4 \cdot 10^5$.
### Sample 1:
Input
Output

```
3
4
0 1 0 3
3
0 0 0
5
0 0 0 0 2

```

```
4 1 2 3
3 1 2
-1

```

### Explanation:

 **Test case 1:**  For the students $4, 1, 2, 3$ (from left to right), the numbers of taller students on their left and on their right are $(0, 0)$, $(1, 2)$, $(1, 1)$ and $(1, 0)$. Each pair differs by at most $1$, and students $1$ and $3$ stand at positions $2$ and $4$, as requested.

 **Test case 2:**  For the students $3, 1, 2$, the numbers of taller students on their left and on their right are $(0, 0)$, $(1, 1)$ and $(1, 0)$.

 **Test case 3:**  It can be shown that no valid arrangement exists.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:40:05.903Z  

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

	public static void main (String[] args) throws java.lang.Exception
	{
		int T = ni();
		StringBuilder sb = new StringBuilder();
		while (T-- > 0) {
			int n = ni();
			int[] a = new int[n + 2];
			for (int i = 1; i <= n; i++) a[i] = ni();
			int[] res = new int[n + 2];
			boolean ok = true;
			int m;
			if (n % 2 == 1) {
				int c = (n + 1) / 2;
				if (a[c] != 0 && a[c] != 1) ok = false;
				res[c] = 1;
				m = (n - 1) / 2;
				for (int d = 1; d <= m && ok; d++) {
					int p = c - d, q = c + d, x = 2 * d;
					ok = solve(a, res, p, q, x);
				}
			} else {
				m = n / 2;
				for (int d = 1; d <= m && ok; d++) {
					int p = n / 2 - d + 1, q = n / 2 + d, x = 2 * d - 1;
					ok = solve(a, res, p, q, x);
				}
			}
			if (!ok) {
				sb.append("-1\n");
			} else {
				for (int i = 1; i <= n; i++) {
					sb.append(res[i]);
					sb.append(i == n ? '\n' : ' ');
				}
			}
		}
		System.out.print(sb);
	}

	// pair positions p<q with heights x, x+1. option 1: p=x,q=x+1; option 2: p=x+1,q=x
	static boolean solve(int[] a, int[] res, int p, int q, int x) {
		int opt = 0;
		if (a[p] != 0) {
			if (a[p] == x) opt = 1;
			else if (a[p] == x + 1) opt = 2;
			else return false;
		}
		if (a[q] != 0) {
			int o;
			if (a[q] == x + 1) o = 1;
			else if (a[q] == x) o = 2;
			else return false;
			if (opt != 0 && opt != o) return false;
			opt = o;
		}
		if (opt == 0) opt = 1;
		if (opt == 1) {
			res[p] = x;
			res[q] = x + 1;
		} else {
			res[p] = x + 1;
			res[q] = x;
		}
		return true;
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PHOTOSHT)