class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        int start = -1;
        int window = 0;
        long total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > r) {
                start = i;
                window = 0;
            } else if (arr[i] >= l) {
                window = i - start;
            }
            total += window;
        }

        return (int) total;
    }
}