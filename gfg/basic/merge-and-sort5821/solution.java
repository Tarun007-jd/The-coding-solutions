class Solution {
  public ArrayList<Integer> mergeNsort(int[] arr1, int[] arr2) {
    // code here
    var set = new TreeSet<Integer>();
    for (int i = 0; i < arr1.length; i++) {
      set.add(arr1[i]);
    }
    for (int i = 0; i < arr2.length; i++) {
      set.add(arr2[i]);
    }
    var al=new ArrayList<Integer>(set);
    return al;
  }
}
