class Solution {
    public int findMiddleIndex(int[] arr) {
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int leftsum=0;
        for(int i=0;i<arr.length;i++){
            int rightsum=sum-leftsum-arr[i];
            if(leftsum==rightsum){
                return i;
            }
            leftsum+=arr[i];
        }
        return -1;
    }
}