import java.util.*;

class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, temp, ans);

        return ans;
    }

    public void backtrack(int[] nums, boolean[] used,
                          List<Integer> temp,
                          List<List<Integer>> ans) {

        // Base condition
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Try every element
        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Choose
            temp.add(nums[i]);
            used[i] = true;

            // Explore
            backtrack(nums, used, temp, ans);

            // Undo (Backtrack)
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}