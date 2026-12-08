class Solution {
    String merge(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int j = 0;
        int n1 = s1.length();
        int n2 = s2.length();
        while (i < n1 || j < n2) {
            if (i < n1) {
                sb.append(s1.charAt(i));
                i++;
            }
            if (j < n2) {
                sb.append(s2.charAt(j));
                j++;
            }
        }
        return sb.toString();
    }
}