class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        /*
        idea: we can perform binary search on rows and then cols, so 2 binary searches, we can also 
        consider the matrix as a large 1d array, considering that the matrix is sorted. so 1 search
        */
        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0;
        int right = rows * cols -1;

        while (left <= right) {
            int mid = left + ((right - left)/2);
            int row = mid /cols;
            int col = mid % cols;
            if (matrix[row][col] < target) left = mid +1;
            else if (matrix[row][col] > target) right = mid -1;
            else return true;
        }
        return false;
    }
}
