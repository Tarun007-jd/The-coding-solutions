class Solution {
    public String concatReverse(String s1, String s2) {
        // code here
        String s3=s1+s2;
        StringBuilder ans=new StringBuilder();
        for(int i=s3.length()-1;i>=0;i--){
            ans.append(s3.charAt(i));
        }
        return ans.toString();
    }
}