class Solution {
    public static boolean isPalinArray(int[] arr) {
        // code here.
        boolean pal=true;
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int rev=0;
            while(num>0){
                int d=num%10;
                rev=rev*10+d;
                num/=10;
            }
            if(rev!=arr[i]){
                return false;
            }
        }
        return true;
    }
}