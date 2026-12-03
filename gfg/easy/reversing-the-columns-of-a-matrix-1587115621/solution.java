class Solution {
    // Function to reverse the columns of a matrix.
    static void reverseCol(int mat[][]) {
        // code here
        int r=mat.length;
        int c=mat[0].length;
        for(int i=0;i<r;i++){
            int left=0;
            int right=c-1;
            while(left<right){
                int temp=mat[i][left];
                mat[i][left]=mat[i][right];
                mat[i][right]=temp;
                left++;right--;
            }
        }
        
    }
}
