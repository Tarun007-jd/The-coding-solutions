class Solution {
    String removeDuplicates(String s) {
        boolean[] seen = new boolean[60];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!seen[ch-'A']) {
                seen[ch-'A'] = true;
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}