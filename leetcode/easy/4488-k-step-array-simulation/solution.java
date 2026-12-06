
class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;

        for (int t = 0; t < k; t++) {
            int updated[] = nums.clone();

            for (int i = 0; i < n; i++) {
                int change = 0;

                if (i > 0 && nums[i] > nums[i - 1]) {
                    change++;
                }

                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    change--;
                }

                updated[i] = nums[i] + change;
            }

            nums = updated;
        }

        return nums;
    }
}
