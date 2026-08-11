class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix.length<=0)
            return false;

        int c1=0,c2=matrix[0].length-1;
        int r1=0,r2=matrix.length-1;

        while(c1<=c2&&r1<=r2){
            if(matrix[r1][c2]<target){
                r1++;
            }else if(matrix[r1][c2]>target){
                c2--;
            }else{
                return true;
            }

            if(matrix[r2][c1]>target){
                r2--;
            }else if(matrix[r2][c1]<target){
                c1++;
            }else{
                return true;
            }
        }

        return false;
    }
}
