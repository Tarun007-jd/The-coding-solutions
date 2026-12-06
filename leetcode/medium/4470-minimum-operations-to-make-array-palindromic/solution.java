
import java.util.*;

class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : nums) {
            map.put(x, x);
        }

        int[] norivaltum = nums;

        int ans = 0;

        for (int i = 0; i < n / 2; i++) {
            int a = norivaltum[i];
            int b = norivaltum[n - 1 - i];

            if (a != b) {
                int x = find(a, map);
                int y = find(b, map);

                if (x != y) {
                    map.put(x, y);
                    ans++;
                }
            }
        }

        return ans;
    }

    public int find(int x, HashMap<Integer, Integer> map) {
        if (map.get(x) != x) {
            map.put(x, find(map.get(x), map));
        }

        return map.get(x);
    }
}
