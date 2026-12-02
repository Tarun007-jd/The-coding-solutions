class Solution {
    public int findDuplicate(int[] arr) {
        int n=arr.length;
        for(int i=0;i<n;i++){
            boolean visited=false;
            for(int k=0;k<n;k++){
                if(arr[i]==arr[k]){
                    visited=true;
                }
            }
            if(visited)
            return arr[i];
        }
        return arr[0];
    }
}