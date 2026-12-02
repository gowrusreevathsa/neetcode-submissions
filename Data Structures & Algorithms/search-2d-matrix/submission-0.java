class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int l = 0, r = rows * cols - 1;

        while(l <= r) {
            int m = (l + r) / 2;
            int _r = m / cols;
            int _c = m % cols;
            
            if(matrix[_r][_c] == target) {
                return true;
            }
            if(matrix[_r][_c] > target) {
                r = m - 1;
            }
            else {
                l = m + 1;
            }
        }

        return false;
    }
}
