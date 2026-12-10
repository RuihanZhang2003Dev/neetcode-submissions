class NumMatrix {

    // idea: dont store the matrix itself, store the range sum of the whole area from 00 to the 
    // current position at the right bottom corner
    int[][] sum;
    public NumMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        sum = new int[rows+1][cols+1];

        for (int row = 0; row < rows; row++) {
            int prefix = 0; // prefix is for the row, so all we need is the sum of previous row + 
            // prefix of current row
            for (int col = 0; col < cols; col++) {
                prefix += matrix[row][col]; 
                int top = sum[row][col+1];
                sum[row+1][col+1] = top + prefix;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; col1++; row2++; col2++;
        int topLeft = sum[row1-1][col1-1];
        int topRight = sum[row1-1][col2];
        int bottomRight = sum[row2][col2];
        int bottomLeft = sum[row2][col1 -1];
        return bottomRight - topRight- bottomLeft + topLeft;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */