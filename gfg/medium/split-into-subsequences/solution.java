import java.util.ArrayList;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();

        for (int x : arr) {
            int low = 0, high = tails.size();

            // Find the first index where tails.get(mid) > x (upper bound)
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (tails.get(mid) <= x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            if (low == tails.size()) {
                tails.add(x);
            } else {
                tails.set(low, x);
            }
        }

        return tails.size();
    }
}