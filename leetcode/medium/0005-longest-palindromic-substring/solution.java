class Solution {
    public static String expandAroundCenter(String s,int left,int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;right++;
        }
        return s.substring(left+1,right);
    }

    public String longestPalindrome(String s) {
        if(s.length()<=1) return s;
        String longest="";
        for(int i=0;i<s.length();i++){
            String odd=expandAroundCenter(s,i,i);   // for odd length palindrome the center is (center = i)
            String even=expandAroundCenter(s,i,i+1);  // for even length palindrome the ( center = i, i+1)
            if(odd.length()>longest.length())longest=odd; // update the longest
            if(even.length()>longest.length())longest=even;
        }
        return longest;
    }
}