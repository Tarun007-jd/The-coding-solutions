class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        for (int i = num / 2; i <= num; i++) {
            int temp = i;
            int rev = 0;
            while (temp > 0) {
                rev = rev * 10 + (temp % 10);
                temp /= 10;
            }
            if (i + rev == num) {
                return true;
            }
        }
        return false;
    }
}