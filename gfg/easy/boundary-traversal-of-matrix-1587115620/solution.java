class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {

        ArrayList<Integer> al = new ArrayList<>();

        int r = mat.length;
        int c = mat[0].length;

        // Single row
        if (r == 1) {
            for (int j = 0; j < c; j++) {
                al.add(mat[0][j]);
            }
            return al;
        }

        // Single column
        if (c == 1) {
            for (int i = 0; i < r; i++) {
                al.add(mat[i][0]);
            }
            return al;
        }

        // 1. Top row: Left to Right
        for (int j = 0; j < c; j++) {
            al.add(mat[0][j]);
        }

        // 2. Right column: Top to Bottom
        for (int i = 1; i < r; i++) {
            al.add(mat[i][c - 1]);
        }

        // 3. Bottom row: Right to Left
        for (int j = c - 2; j >= 0; j--) {
            al.add(mat[r - 1][j]);
        }

        // 4. Left column: Bottom to Top
        for (int i = r - 2; i >= 1; i--) {
            al.add(mat[i][0]);
        }

        return al;
    }
}