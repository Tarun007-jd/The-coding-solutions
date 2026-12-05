class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long tot=0;
        for(int x:nums){
            tot+=x;
        }
        if(tot==k){
            return new int[0];
        }
        Arrays.sort(nums);
        
        long sum=0;
        
        for(int i=0;i<nums.length;i++){
            
            sum+=nums[i];
            
            if(sum==k){
                int last=nums.length-1;
                if(nums[i]!=nums[last]){
                
                    int t=nums[i];
                    nums[i]=nums[last];
                    nums[last]=t;
            }
            else if(nums[0]!=nums[last]){
                int temp=nums[0];
                nums[0]=nums[last];
                nums[last]=temp;
            }
                else{
                    return new int[0];
                }
                break;
        }
        }
        return nums;
    }
}