class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        if(n<=2){
            return 1;
        }
        return (n+1)/2;
    }
}