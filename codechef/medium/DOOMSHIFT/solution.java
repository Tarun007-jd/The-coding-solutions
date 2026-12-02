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