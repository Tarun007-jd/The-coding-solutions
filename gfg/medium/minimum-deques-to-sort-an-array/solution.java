import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        Integer[] pos = new Integer[n];
        for (int i = 0; i < n; i++) {
            pos[i] = i;
        }

        Arrays.sort(pos, Comparator.comparingInt(i -> arr[i]));

        int deques = 1;
        boolean decreasing = true;

        for (int i = 1; i < n; i++) {
            if (decreasing) {
                if (pos[i] > pos[i - 1]) {
                    decreasing = false;
                }
            } else {
                if (pos[i] < pos[i - 1]) {
                    deques++;
                    decreasing = true;
                }
            }
        }

        return deques;
    }
}