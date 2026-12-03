class Solution {
    public boolean identicalMat(int[][] mat1, int[][] mat2) {
        // code here
        boolean id=true;
        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat2.length;j++){
                if(mat1[i][j]!=mat2[i][j]){
                    id=false;
                    break;
                }
            }
        }
        return id;
    }
}