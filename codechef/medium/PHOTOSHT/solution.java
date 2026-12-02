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