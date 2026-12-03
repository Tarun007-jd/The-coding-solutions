
class Solution {
    static void interchangeRows(int[][] mat) {

        int n = mat.length;

        int top = 0;
        int bottom = n - 1;

        while (top < bottom) {

            int[] temp = mat[top];
            mat[top] = mat[bottom];
            mat[bottom] = temp;

            top++;
            bottom--;
        }
    }
}
