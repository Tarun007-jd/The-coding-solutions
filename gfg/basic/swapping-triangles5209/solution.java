class Solution {
  void swapTriangle(int mat[][]) {
    // code here
    int r = mat.length;
    int c = mat[0].length;
    int tr[][]=new int[r][c];
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            tr[j][i]=mat[i][j];
        }
    }
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            mat[i][j]=tr[i][j];
        }
    }
    
  }
};