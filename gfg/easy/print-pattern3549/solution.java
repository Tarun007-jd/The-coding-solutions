class Solution {
  private void buildPattern(int n, ArrayList<Integer> result) {
    result.add(n);
    if (n <= 0) {
      return;
    }
    buildPattern(n - 5, result);
    result.add(n);
  }

  public ArrayList<Integer> pattern(int n) {
    ArrayList<Integer> result = new ArrayList<>();
    buildPattern(n, result);
    return result;
  }
}