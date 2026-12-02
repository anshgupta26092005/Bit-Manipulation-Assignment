class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int colums = matrix[0].length;
        int i = 0 ; 
        int j = colums-1;
        while(j>=0&& i<rows){
            if(matrix[i][j]== target){
                return true;
            }
            else if(matrix[i][j]>target){
                j--;
            }else if(matrix[i][j]<target) {
                i++;
            }
        }
          return false;
    }
}