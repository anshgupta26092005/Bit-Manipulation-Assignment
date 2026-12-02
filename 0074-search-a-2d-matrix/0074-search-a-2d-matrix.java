class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int colums = matrix[0].length;
        int left = 0 ; 
        int right = rows * colums-1;
        while(left<=right){
            int mid = left +(right-left)/2;
            int i = mid/colums;
            int j = mid%colums;
                if (matrix[i][j] == target) {
                return true;
            } else if (matrix[i][j] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;   
    }
}