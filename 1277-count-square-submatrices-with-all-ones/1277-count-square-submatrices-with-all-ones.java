class Solution {
    public int countSquares(int[][] matrix) {
         int m=matrix.length;
         int n=matrix[0].length;
         int[][]dp=new int[m][n];
         int total=0;
         for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==1&&i>0&&j>0){
                    int top=matrix[i-1][j];
                    int left=matrix[i][j-1];
                    int diagonal=matrix[i-1][j-1];
                    matrix[i][j]=1+Math.min(diagonal,Math.min(top,left));
                }
                total+=matrix[i][j];
            }
         }
         return total;
    }
}