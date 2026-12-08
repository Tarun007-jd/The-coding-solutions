class Solution {
    int isSame(String s) {
        int n = s.length(), c = 0, num = 0, p = 1;
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch) && c == 0) {
                if (ch != '0') num = (p > n) ? n + 1 : num + (ch - '0') * p;
                if (p <= n) p *= 10;
            } else {
                c++;
            }
        }
        return (c == num && c != n) ? 1 : 0;
    }
}