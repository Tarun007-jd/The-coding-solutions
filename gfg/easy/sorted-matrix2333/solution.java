class Solution {
    public int[][] sortedMatrix(int mat[][]) {
        // code here
        int r=mat.length;
        int c=mat[0].length;
        int ans[]=new int[r*c];
        int k=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                ans[k++]=mat[i][j];
            }
        }
        Arrays.sort(ans);
        k=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                mat[i][j]=ans[k++];
            }
        }
        return mat;
    }
};