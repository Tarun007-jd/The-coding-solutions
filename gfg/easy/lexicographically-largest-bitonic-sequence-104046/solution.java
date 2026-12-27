class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long maxLen = 2L * (r - l) + 1;
        if (n > maxLen) {
            return new int[]{-1};
        }

        int dec = Math.min(r - l, n - 2);
        int inc = n - dec;

        int[] res = new int[n];
        int idx = 0;

        // Strictly increasing part ending at peak r
        int start = r - inc + 1;
        for (int val = start; val <= r; val++) {
            res[idx++] = val;
        }

        // Strictly decreasing part starting from r - 1
        for (int val = r - 1; idx < n; val--) {
            res[idx++] = val;
        }

        return res;
    }
}