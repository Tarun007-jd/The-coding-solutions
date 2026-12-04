class Solution {
    public static ArrayList<Integer> valEqualToPos(int[] arr) {
        // code here
        var al=new ArrayList<Integer>();
        int j=1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==j){
                al.add(arr[i]);
            }j++;
        }
        return al;
    }
}
