import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            update(bit, n, i, 1);
        }

        int[] res = new int[n];
        int pos = 0;

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            pos = (pos + k) % rem;

            // Find the (pos + 1)-th available slot (1-based index)
            int idx = findKth(bit, n, pos + 1);
            res[idx - 1] = k;
            update(bit, n, idx, -1);
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int x : res) {
            ans.add(x);
        }
        return ans;
    }

    private void update(int[] bit, int n, int idx, int delta) {
        for (; idx <= n; idx += idx & -idx) {
            bit[idx] += delta;
        }
    }

    private int findKth(int[] bit, int n, int k) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        while (bitMask > 0) {
            int next = idx + bitMask;
            if (next <= n && bit[next] < k) {
                k -= bit[next];
                idx = next;
            }
            bitMask >>= 1;
        }
        return idx + 1;
    }
}