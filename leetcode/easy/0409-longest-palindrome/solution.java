class Solution {
    public int longestPalindrome(String s) {
        int arr[]=new int[126];
        for(char c:s.toCharArray()){
            arr[c]++;
        }
        int length=0;
        boolean hasOdd=false;
        for(int count:arr){
            if(count%2==0){
                length+=count;
            }
            else{
                length+=count-1;
                hasOdd=true;
            }
        }
        return hasOdd?length+1:length;
    }
}