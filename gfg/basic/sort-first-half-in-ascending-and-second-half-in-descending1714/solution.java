import java.util.ArrayList;
import java.util.Arrays;

class Solution {
  public ArrayList<Integer> customSort(int[] arr) {
    int n = arr.length;
    int mid = n / 2;

    // 1. Sort the first half [0, mid) in ascending order
    Arrays.sort(arr, 0, mid);

    // 2. Sort the second half [mid, n) in ascending order first...
    Arrays.sort(arr, mid, n);

    // 3. ...then reverse the second half to make it descending
    int left = mid;
    int right = n - 1;
    while (left < right) {
      int temp = arr[left];
      arr[left] = arr[right];
      arr[right] = temp;
      left++;
      right--;
    }

    // 4. Add elements to ArrayList
    ArrayList<Integer> result = new ArrayList<>(n);
    for (int i = 0; i < n; i++) {
      result.add(arr[i]);
    }

    return result;
  }
}