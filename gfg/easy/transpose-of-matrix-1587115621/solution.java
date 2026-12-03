class Solution {
    public int[][] transpose(int[][] mat) {
        // code here
        int tr[][]=new int[mat[0].length][mat.length];
            for(int i=0;i<mat.length;i++){
                for(int j=0;j<mat[0].length;j++){
                    tr[i][j]=mat[j][i];
                }
            }
        return tr;
    }
}