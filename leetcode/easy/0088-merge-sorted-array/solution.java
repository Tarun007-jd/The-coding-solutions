class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        var al = new ArrayList<Integer>();
        for (int i = 0; i < m; i++) {
            al.add(nums1[i]);
        }
        for (int i = 0; i < n; i++) {
            al.add(nums2[i]);
        }
        Collections.sort(al);
        for (int i = 0; i < m + n; i++) {
            nums1[i] = al.get(i);
        }
    }
}