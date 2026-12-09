class Solution {
    public static boolean isRotated(String s1, String s2) {
        // code here
        int n=s1.length();
        if(n<=1){
            return false;
        }
        String right=s1.substring(2)+s1.substring(0,2);
        String left=s1.substring(n-2)+s1.substring(0,n-2);
        return left.equals(s2) || right.equals(s2);
    }
}