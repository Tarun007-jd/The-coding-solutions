class Solution {
    public int[] countOddEven(int[] arr) {
        // Code here
        
        int eve=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                eve++;
            }
            if (arr[i]%2==1){
                odd++;
            }
        }
        int ans[]={odd,eve};
        return ans;
    }
}