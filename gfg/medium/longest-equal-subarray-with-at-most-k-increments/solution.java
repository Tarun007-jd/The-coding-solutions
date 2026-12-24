import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> maxDeque = new ArrayDeque<>();
        long windowSum = 0;
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            windowSum += arr[right];

            // Maintain deque in decreasing order of values
            while (!maxDeque.isEmpty() && arr[maxDeque.peekLast()] <= arr[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            // Shrink window if increments needed exceed k
            while ((long) arr[maxDeque.peekFirst()] * (right - left + 1) - windowSum > k) {
                windowSum -= arr[left];
                if (maxDeque.peekFirst() == left) {
                    maxDeque.pollFirst();
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}