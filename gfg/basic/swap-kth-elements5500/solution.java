
class Solution {
  public void swapKth(List<Integer> arr, int k) {
    // code here
    int leftIdx = k - 1;
    int rightIdx = arr.size() - k;

    int temp = arr.get(leftIdx);
    arr.set(leftIdx, arr.get(rightIdx));
    arr.set(rightIdx, temp);
  }
}
