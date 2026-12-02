class Solution {
    public ArrayList<Integer> getSmaller(int arr[], int target) {
        // code here
        var al=new ArrayList<Integer>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<target){
                al.add(arr[i]);
            }
        }
        return al;
    }
}