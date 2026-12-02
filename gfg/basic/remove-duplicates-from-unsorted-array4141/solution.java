class Solution {
    static ArrayList<Integer> removeDuplicate(int arr[]) {
        // code here
        LinkedHashSet<Integer> al=new LinkedHashSet<Integer>();
        for(int i=0;i<arr.length;i++){
            al.add(arr[i]);
        }
        return new ArrayList<>(al);
    }
}