class Solution {
    public boolean isToeplitzMatrix(int[][] arr) {
        int r=arr.length;
        int c=arr[0].length;
        for(int i=1;i<r;i++){
            for(int j=1;j<c;j++){
                if(arr[i][j]!=arr[i-1][j-1]){
                    return false;
                }
            }
        }
        return true;
    }
}