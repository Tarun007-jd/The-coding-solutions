import java.util.Arrays;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[] ans = new int[Math.min(n, m)];
        int k = 0;
        for (int i = 0; i < n; i++) {
            boolean found = false;
            for (int j = 0; j < m; j++) {
                if (nums1[i] == nums2[j]) {
                    found = true;
                    break;
                }
            }
            boolean duplicate = false;
            for (int j = 0; j < k; j++) {
                if (ans[j] == nums1[i]) {
                    duplicate = true;
                    break;
                }
            }
            if (found && !duplicate) {
                ans[k++] = nums1[i];
            }
        }
        return Arrays.copyOf(ans, k);
    }
}