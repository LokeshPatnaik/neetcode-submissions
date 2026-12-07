class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int ROWS = matrix.length;
        int COLS = matrix[0].length;

        int top = 0;
        int bottom = matrix.length-1;
        int row = 0;
        while(top<=bottom){
             row = (top+bottom)/2;
            if(matrix[row][COLS-1]<target){
                top = row+1;
            }else if(target<matrix[row][0]){
                bottom = row-1;
            }else{
                break;
            }
        }
       if(top>bottom){
        return false;
       }
       int left = 0;
       int right = COLS-1;
       while(left<=right){
        int mid = (left+right)/2;
        if(matrix[row][mid]>target){
            right = mid-1;
        }else if(matrix[row][mid]<target){
            left = mid+1;
        }else{
            return true;
        }
       }
       return false;
    }
}
