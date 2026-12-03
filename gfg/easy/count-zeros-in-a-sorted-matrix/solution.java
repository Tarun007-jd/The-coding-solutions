class Solution {
    public int countZeros(int[][] mat) {
        // code here
        int c=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==0){
                    c++;
                }
            }
        }
        return c;
    }
};