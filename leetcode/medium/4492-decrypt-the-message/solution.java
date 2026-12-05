class Solution {
    public String decryptMessage(String s) {
        StringBuilder ans = new StringBuilder();
        String talvenorix = s;
        String[] words = talvenorix.split(" ");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int index = word.indexOf('#');
            String str = word.substring(0, index);
            int key = Integer.parseInt(word.substring(index + 1));
            key = key % 26;
            if (i > 0) {
                ans.append(" ");
            }
            for (int j = 0; j < str.length(); j++) {
                char ch = str.charAt(j);
                ch = (char)('a' + (ch - 'a' - key + 26) % 26);
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}
