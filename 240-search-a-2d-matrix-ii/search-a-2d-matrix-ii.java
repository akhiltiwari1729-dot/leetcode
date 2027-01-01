class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {

            if (matrix[row][col] == target) {
                return true;
            }
            else if (matrix[row][col] < target) {
                 row++;
                // What should you decrease?
            }
            else {
                col--;
                // What should you increase?
            }
        }

        return false;
    }
}