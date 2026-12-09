class Solution {
    public char maxOccurringChar(String s) {
        // code here
        int [] freq=new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            freq[c-'a']++;
        }
        int max=0;
        char maxChar=' ';
        for(int i=0;i<26;i++){
            if(freq[i]>max){
                max=freq[i];
                maxChar=(char)('a'+i);
            }
        }
        return maxChar;
    }
}