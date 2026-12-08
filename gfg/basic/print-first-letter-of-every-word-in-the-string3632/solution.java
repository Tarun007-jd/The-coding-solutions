class Solution {
    String firstAlphabet(String s) {
        // code here
        StringBuilder ans=new StringBuilder();
        String words[]=s.split(" +");
        for(int i=0;i<words.length;i++){
            String b=words[i];
            char ch=b.charAt(0);
            ans.append(ch);
        }
        return ans.toString();
    }
};