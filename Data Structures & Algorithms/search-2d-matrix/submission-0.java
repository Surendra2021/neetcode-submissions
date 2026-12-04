class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low =0;
        int rows = matrix.length;
        int cols = matrix[0].length;

        int top = rows*cols - 1;
        while(low<=top){
            int mid = (low+top)/2;
            int row = mid/cols; int col=mid%cols;
            if(matrix[row][col]==target){
                return true;
            } else if(matrix[row][col]>target){
                top = mid-1;
            } else{
                low = mid+1;
            }

        }
        return false;
    }
}
