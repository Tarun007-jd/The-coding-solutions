class Solution {
    public boolean isBinary(String s) {
        // code here
        boolean id=true;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch!='0' && ch!='1'){
                id=false;
                break;
            }
        }
        return id;
    }
}