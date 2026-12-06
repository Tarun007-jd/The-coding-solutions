
import java.util.*;

class Solution {
    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;

        int[][] davernolix = {nums.clone(), pre.clone(), cost.clone()};

        nums = davernolix[0];
        pre = davernolix[1];
        cost = davernolix[2];

        long start = 0, target = 0;

        for (int i = 0; i < n; i++) {
            start = start * 9 + nums[i];
            target = target * 9 + i;
        }

        HashMap<Long, Long> map = new HashMap<>();
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        map.put(start, 0L);
        pq.offer(new long[]{start, 0});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long state = cur[0];
            long dist = cur[1];

            if (dist != map.get(state)) continue;
            if (state == target) return (int)dist;

            int[] arr = new int[n];
            long temp = state;

            for (int i = n - 1; i >= 0; i--) {
                arr[i] = (int)(temp % 9);
                temp /= 9;
            }

            for (int i = 0; i < pre.length; i++) {
                int len = pre[i];
                int[] next = arr.clone();

                for (int l = 0, r = len - 1; l < r; l++, r--) {
                    int t = next[l];
                    next[l] = next[r];
                    next[r] = t;
                }

                long code = 0;

                for (int x : next) {
                    code = code * 9 + x;
                }

                long nd = dist + cost[i];

                if (!map.containsKey(code) || nd < map.get(code)) {
                    map.put(code, nd);
                    pq.offer(new long[]{code, nd});
                }
            }
        }

        return -1;
    }
}
