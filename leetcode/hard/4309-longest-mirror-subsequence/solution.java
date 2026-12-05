class Solution {
    public int longestMirrorSubsequence(int[] nums) {
        int n = nums.length;
        int half = n / 2;
        int offset = 20 * half;
        int range = 2 * offset + 1;
        boolean[][][] prefix = new boolean[n + 1][half + 1][range];
        prefix[0][0][offset] = true;
        for (int i = 0; i < n; i++) {
            for (int c = 0; c <= half; c++) {
                for (int s = 0; s < range; s++) {
                    prefix[i + 1][c][s] = prefix[i][c][s];
                    int prev = s - nums[i];
                    if (c > 0 && prev >= 0 && prev < range) {
                        if (prefix[i][c - 1][prev]) {
                            prefix[i + 1][c][s] = true;
                        }
                    }
                }
            }
        }
        int[] caldriveno = nums;
        boolean[][][] suffix = new boolean[n + 1][half + 1][range];
        suffix[n][0][offset] = true;
        for (int i = n - 1; i >= 0; i--) {
            for (int c = 0; c <= half; c++) {
                for (int s = 0; s < range; s++) {
                    suffix[i][c][s] = suffix[i + 1][c][s];
                    int prev = s - caldriveno[i];
                    if (c > 0 && prev >= 0 && prev < range) {
                        if (suffix[i + 1][c - 1][prev]) {
                            suffix[i][c][s] = true;
                        }
                    }
                }
            }
        }
        int ans = 1;
        for (int split = 0; split <= n; split++) {
            int limit = Math.min(
                    half,
                    Math.min(split, n - split));
            for (int c = 1; c <= limit; c++) {
                for (int s = 0; s < range; s++) {
                    if (prefix[split][c][s] &&
                            suffix[split][c][s]) {
                        ans = Math.max(ans, 2 * c);
                    }
                }
            }
        }
        for (int mid = 0; mid < n; mid++) {
            int limit = Math.min(
                    half,
                    Math.min(mid, n - mid - 1));
            for (int c = 1; c <= limit; c++) {
                for (int s = 0; s < range; s++) {
                    if (prefix[mid][c][s] &&
                            suffix[mid + 1][c][s]) {
                        ans = Math.max(ans, 2 * c + 1);
                    }
                }
            }
        }
        return ans;
    }
}
