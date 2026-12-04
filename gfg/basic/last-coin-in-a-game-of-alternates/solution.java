class Solution {
  public int coin(int[] arr) {
    int minCoin = arr[0];
    for (int i = 1; i < arr.length; i++) {
      if (arr[i] < minCoin) {
        minCoin = arr[i];
      }
    }
    return minCoin;
  }
}