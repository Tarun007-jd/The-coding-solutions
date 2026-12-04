class Solution {
  public int multiply(int[] arr) {
    int mid = arr.length / 2;
    int leftSum = 0;
    int rightSum = 0;

    for (int i = 0; i < mid; i++) {
      leftSum += arr[i];
    }

    for (int i = mid; i < arr.length; i++) {
      rightSum += arr[i];
    }

    return leftSum * rightSum;
  }
}
