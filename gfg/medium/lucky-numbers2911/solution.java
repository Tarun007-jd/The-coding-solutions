class Solution {
  public boolean isLucky(int n) { return check(n, 2); }

  private boolean check(int n, int k) {
    if (k > n) {
      return true;
    }
    if (n % k == 0) {
      return false;
    }
    int nextPos = n - (n / k);
    return check(nextPos, k + 1);
  }
}