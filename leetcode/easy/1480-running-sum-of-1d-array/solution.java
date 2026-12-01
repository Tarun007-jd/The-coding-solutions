class Solution {
    public int[] runningSum(int[] arr) {
        int sum=0;
        int ans[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            ans[i]=sum+arr[i];
            sum=sum+arr[i];
        }
        return ans;
    }
}