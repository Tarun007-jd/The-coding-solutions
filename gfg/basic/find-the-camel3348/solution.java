class Solution {
    int countCamelCase(String s) {

        // code here
        int c=0;
        for(int i=0;i<s.length();i++){
            if(Character.isUpperCase(s.charAt(i))){
                c++;
            }
        }
        return c;
    }
}