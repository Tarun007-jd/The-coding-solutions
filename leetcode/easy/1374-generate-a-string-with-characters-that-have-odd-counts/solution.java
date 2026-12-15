class Solution {
    public String generateTheString(int n) {
        String ans="";
        if(n==1){
            return "a";
        }
        if(n%2==0){
        for(int i=0;i<n-1;i++){
            ans+="a";
        }
        if(ans.length()<n){
            ans+="b";
        }}
        else{
            ans+="a";
            for(int i=0;i<n-2;i++){
                ans+="b";
            }
            ans+="c";
        }
        return ans;
    }
}