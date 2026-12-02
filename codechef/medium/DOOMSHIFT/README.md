# DOOMSHIFT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### For I am Doom

 *"For I am Doom. And even Doom requires processing power."* 

Doctor Doom's mainframe works with $N$-bit integers ($0 \leq x \lt 2^N$).
To decrypt a signal $x$ with a key $K$, it computes

$$ f(x) = \left((x \cdot 2^K) \bmod 2^N \right) \oplus \left\lfloor x / 2^K \right\rfloor, $$

that is, the XOR of $x$ shifted left by $K$ bits (keeping only the lowest $N$ bits) and $x$ shifted right by $K$ bits.

Given $N$, $K$, a limit $M$ and a target $Y$, count the integers $x$ with $0 \leq x \leq M$ such that $f(x) = Y$.
$M$ and $Y$ are given as binary strings of length $N$.

Since the answer can be large, output it modulo $998\,244\,353$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of three lines of input. The first line of each test case contains two space-separated integers $N$ and $K$. The second line contains a binary string of length $N$ — the integer $M$, most significant bit first. The third line contains a binary string of length $N$ — the integer $Y$, most significant bit first.
### Output Format

For each test case, output on a new line the number of integers $x$ with $0 \leq x \leq M$ and $f(x) = Y$, modulo $998\,244\,353$.

### Constraints
- $1 \leq T \leq 10^4$
- $2 \leq N \leq 2 \cdot 10^5$
- $1 \leq K \lt N$
- The two strings consist of the characters 0 and 1 and have length exactly $N$.
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
4
4 1
1011
0010
5 2
11010
10001
8 3
10101111
00110100
6 1
100101
110000

```

```
1
2
3
0

```

### Explanation:

 **Test case 1:**  The only value $x \leq M$ with $f(x) = Y$ is `0001`: shifting it left by $1$ gives `0010` and shifting it right by $1$ gives `0000`, so $f(x) =$ `0010` $= Y$.

 **Test case 2:**  The values $x \leq M$ with $f(x) = Y$ are `00100` and `10101`.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:41:18.774Z  

```java
import java.util.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
		final long MOD = 998244353L;
		long[] pw = new long[200005];
		pw[0] = 1;
		for (int i = 1; i < pw.length; i++) pw[i] = pw[i - 1] * 2 % MOD;
		int T = Integer.parseInt(br.readLine().trim());
		StringBuilder sb = new StringBuilder();
		while (T-- > 0) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());
			String ms = br.readLine().trim();
			String ys = br.readLine().trim();
			int[] y = new int[n], m = new int[n];
			for (int i = 0; i < n; i++) {
				y[i] = ys.charAt(n - 1 - i) - '0';
				m[i] = ms.charAt(n - 1 - i) - '0';
			}
			boolean bad = false;
			for (int i = 0; i < k; i++) {
				if (i + k >= n && y[i] != 0) bad = true;
			}
			int chains = Math.min(2 * k, n);
			int[] c = new int[n];
			int[] s = new int[chains];
			Arrays.fill(s, -1);
			for (int r = 0; r < chains && !bad; r++) {
				if (r >= k) s[r] = y[r - k];
				int cc = 0;
				int j = r;
				while (true) {
					c[j] = cc;
					int i = j + k;
					if (j + 2 * k < n) {
						cc ^= y[i];
						j += 2 * k;
					} else {
						if (i < n) {
							int need = y[i] ^ cc;
							if (s[r] != -1 && s[r] != need) bad = true;
							s[r] = need;
						}
						break;
					}
				}
			}
			if (bad) {
				sb.append("0\n");
				continue;
			}
			int fr = 0;
			for (int r = 0; r < chains; r++) if (s[r] == -1) fr++;
			int[] asg = new int[chains];
			Arrays.fill(asg, -1);
			long ans = 0;
			boolean full = true;
			for (int p = n - 1; p >= 0; p--) {
				int r = p % (2 * k);
				int mb = m[p];
				if (s[r] != -1) {
					int val = s[r] ^ c[p];
					if (mb == 1 && val == 0) ans += pw[fr];
					if (val != mb) { full = false; break; }
				} else if (asg[r] != -1) {
					int val = asg[r] ^ c[p];
					if (mb == 1 && val == 0) ans += pw[fr];
					if (val != mb) { full = false; break; }
				} else {
					if (mb == 1) ans += pw[fr - 1];
					asg[r] = mb ^ c[p];
					fr--;
				}
				ans %= MOD;
			}
			if (full) ans++;
			ans %= MOD;
			sb.append(ans).append('\n');
		}
		System.out.print(sb);
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DOOMSHIFT)