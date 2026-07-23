class Solution {
    public int[][] transpose(int[][] matrix) {
        int row_l = matrix.length;
        int col_l = matrix[0].length;

        // Need to return the transpose of the matrix.
        // Basically columns become rows & rows become columns

        int[][] transpose = new int[col_l][row_l];

        // Can you do in-place for non-square matrix ?
        for (int i=0; i<row_l; i++) {
            for (int j=0; j<col_l; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        return transpose;
    }
}