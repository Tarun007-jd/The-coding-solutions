class Solution {
    public static boolean matSearch(int mat[][], int x) {
        // code here
        boolean found=false;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(x==mat[i][j]){
                    found=true;
                }
            }
        }
        return found;
    }
}