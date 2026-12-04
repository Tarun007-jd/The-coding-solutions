class Solution {
  public boolean checkElements(int start, int end, int[] arr) {
    boolean[] present = new boolean[end + 1];
    for (int i = 0; i < arr.length; i++) {
      int val = arr[i];
      if (val >= 0 && val <= end) {
        present[val] = true;
      }
    }
    for (int num = start; num <= end; num++) {
      if (!present[num]) {
        return false;
      }
    }
    return true;
  }
}