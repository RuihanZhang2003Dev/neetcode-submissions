class NumMatrix {
    
    int[][] sums;
    public NumMatrix(int[][] matrix) {
        // idea: use prefix sums: to compute any rectangle, get 4 corners, reduce from bottom right
        int rows = matrix.length;
        int cols = matrix[0].length;

        sums = new int[rows+1][cols +1];
        // compute the prefix sum

        for (int row = 0; row < rows; row++) {
            int prefix = 0;
            for (int col = 0; col < cols; col++) {
                prefix += matrix[row][col]; // sum before the current row and col
                int above = sums[row][col+1];  // sum above the current row
                sums[row+1][col+1] = prefix + above;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; row2++; col1++; col2++;
        int bottomRight = sums[row2][col2];
        int above = sums[row1 -1][col2];
        int left = sums[row2][col1 -1];
        int topLeft = sums[row1-1][col1-1];

        return bottomRight - left- above + topLeft;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */