class Solution {
    public void addMat(int[][] a, int[][] b) {
        // code here
        int ans[][]=new int[a.length][b.length];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                a[i][j]=a[i][j]+b[i][j];
            }
        }
    }
}