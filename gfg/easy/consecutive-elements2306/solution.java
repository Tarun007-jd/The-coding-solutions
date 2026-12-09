class Solution {
  public String removeDuplicates(String s) {
    if (s == null || s.length() == 0) {
      return "";
    }
    StringBuilder ans = new StringBuilder();
    ans.append(s.charAt(0));
    for (int i = 1; i < s.length(); i++) {
      if (s.charAt(i) != s.charAt(i - 1)) {
        ans.append(s.charAt(i));
      }
    }
    return ans.toString();
  }
}