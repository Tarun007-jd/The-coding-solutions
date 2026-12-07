class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String [] words=s.split(" +");
        StringBuilder res=new StringBuilder();
        for(String word : words){
            res.append(new StringBuilder(word).reverse()).append(" ");
        }
        return res.toString().trim();
    }
}