class Solution {
    public static int[] colSum(int mat[][]) {
        // Code Here
        int ans[]=new int[mat[0].length];
        for(int i=0;i<mat[0].length;i++){
            int sum=0;
            for(int j=0;j<mat.length;j++){
                sum=sum+mat[j][i];
            }
            ans[i]=sum;
        }
        return ans;
    }
}