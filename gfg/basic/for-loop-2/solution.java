class Solution {
    public String getEvenCharacters(String s) {
        // code here
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(i%2==0){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}