class Solution {
    String uncommonChars(String s1, String s2) {
        boolean [] v1=new boolean[26];
        for(int i=0;i<s1.length();i++){
            v1[s1.charAt(i)-'a']=true;
        }
        boolean [] v2=new boolean[26];
        for(int i=0;i<s2.length();i++){
            v2[s2.charAt(i)-'a']=true;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<26;i++){
            if(v1[i]!=v2[i]){
                sb.append((char)('a'+i));
            }
        }
        return sb.toString(); 
    }
}