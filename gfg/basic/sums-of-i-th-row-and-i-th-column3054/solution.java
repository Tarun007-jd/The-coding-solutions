class Solution {
    public boolean sumOfRowCol(int[][] mat) {
        // code here
        boolean id=true;
        int r=mat.length;
        int c=mat[0].length;
        int limit=Math.min(r,c);
        
        for(int i=0;i<limit;i++){
            int rsum=0;
            int csum=0;
            for(int j=0;j<c;j++){
                rsum=rsum+mat[i][j];
            }
            for(int j=0;j<r;j++){
                csum=csum+mat[j][i];
            }
           
            if(rsum!=csum){
                id=false;
                break;
            }
        }
        return id;
    }
}