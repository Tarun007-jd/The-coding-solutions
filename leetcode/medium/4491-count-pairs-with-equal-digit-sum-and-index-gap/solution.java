class Solution {
    public long countPairs(int[] nums, int d) {
        int []freq=new int[100];
        long ans=0;
        for(int j=Math.max(1,d);j<nums.length;j++){
            int l=0;int r=0;
            for(int x=nums[j-d];x>0;x/=10) l+=x%10;
            for(int x=nums[j];x>0;x/=10) r+=x%10;
            freq[l]++;
            ans+=freq[r];
        }
        return ans;
    }
}