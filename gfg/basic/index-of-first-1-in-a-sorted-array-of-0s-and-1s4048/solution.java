class Solution {
    public int firstIndex(int arr[]) {
        // code here
        int c=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                c=i;
                break;
            }
        }
        return c;
    }
}