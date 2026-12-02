class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        int index=-1;
        int val=-1;
        for(int i=arr.length-1;i>0;i--){
            
                if(arr[i]==arr[i-1]){
                    index=i;
                    val=arr[i];
                    break;
                }
            }
        int ans[]={index,val};
        return ans;
    }
}
